import java.io.*;
import java.util.ArrayList;

public class FileManager {

    private static final String FILE_NAME = "bookings.txt";

    public static void saveBookings(ArrayList<Booking> bookings) {

        try {

            BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME));

            for (Booking booking : bookings) {

                bw.write(
                        booking.getCustomerName() + "," +
                        booking.getRoomNumber() + "," +
                        booking.getRoomCategory() + "," +
                        booking.getAmount() + "," +
                        booking.getCheckInDate() + "," +
                        booking.getCheckOutDate() + "," +
                        booking.getPaymentStatus()
                );

                bw.newLine();

            }

            bw.close();

        }

        catch (IOException e) {

            e.printStackTrace();

        }

    }

    public static ArrayList<Booking> loadBookings() {

        ArrayList<Booking> bookings = new ArrayList<>();

        File file = new File(FILE_NAME);

        if (!file.exists()) {

            return bookings;

        }

        try {

            BufferedReader br = new BufferedReader(new FileReader(file));

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length == 7) {

                    Booking booking = new Booking(

                            data[0],
                            Integer.parseInt(data[1]),
                            data[2],
                            Double.parseDouble(data[3]),
                            data[4],
                            data[5],
                            data[6]

                    );

                    bookings.add(booking);

                }

            }

            br.close();

        }

        catch (Exception e) {

            e.printStackTrace();

        }

        return bookings;

    }

    public static void saveBooking(Booking booking) {

        try {

            FileWriter fw = new FileWriter(FILE_NAME, true);
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write(booking.toString());
            bw.newLine();

            bw.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public static ArrayList<String> getBookings() {

        ArrayList<String> list = new ArrayList<>();

        try {

            File file = new File(FILE_NAME);

            if (!file.exists()) {
                file.createNewFile();
            }

            BufferedReader br = new BufferedReader(new FileReader(file));

            String line;

            while ((line = br.readLine()) != null) {

                list.add(line);

            }

            br.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;

    }

    public static void deleteBooking(int roomNo) {

        ArrayList<String> list = getBookings();

        try {

            BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME));

            for (String s : list) {

                String data[] = s.split(",");

                if (data.length > 1 && Integer.parseInt(data[1]) != roomNo) {

                    bw.write(s);
                    bw.newLine();

                }

            }

            bw.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}