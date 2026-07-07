import java.util.ArrayList;

public class Hotel {

    private static ArrayList<Room> rooms;
    private static ArrayList<Booking> bookings;

    static {
        rooms = new ArrayList<>();
        bookings = FileManager.loadBookings();
        initializeRooms();
        updateRoomStatus();
    }

    private static void initializeRooms() {
        rooms.add(new Room(101, "Standard", 1500));
        rooms.add(new Room(102, "Standard", 1500));
        rooms.add(new Room(103, "Standard", 1500));

        rooms.add(new Room(201, "Deluxe", 2500));
        rooms.add(new Room(202, "Deluxe", 2500));
        rooms.add(new Room(203, "Deluxe", 2500));

        rooms.add(new Room(301, "Suite", 5000));
        rooms.add(new Room(302, "Suite", 5000));
    }

    private static void updateRoomStatus() {
        for (Booking booking : bookings) {
            for (Room room : rooms) {
                if (room.getRoomNumber() == booking.getRoomNumber()) {
                    room.setBooked(true);
                }
            }
        }
    }

    public static ArrayList<Room> getRooms() {
        return rooms;
    }

    public static ArrayList<Booking> getBookings() {
        return bookings;
    }

    public static Room searchRoom(int roomNumber) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber) {
                return room;
            }
        }
        return null;
    }

    public static Room getRoom(int roomNumber) {
        return searchRoom(roomNumber);
    }

    public static void addBooking(Booking booking) {
        bookings.add(booking);
        FileManager.saveBooking(booking);
    }

    public static boolean bookRoom(String customerName,
                            int roomNumber,
                            String checkIn,
                            String checkOut) {

        Room room = searchRoom(roomNumber);
        if (room == null) {
            return false;
        }
        if (room.isBooked()) {
            return false;
        }
        room.setBooked(true);

        Booking booking = new Booking(
                customerName,
                room.getRoomNumber(),
                room.getCategory(),
                room.getPrice(),
                checkIn,
                checkOut,
                "Paid"
        );

        bookings.add(booking);
        FileManager.saveBookings(bookings);
        return true;
    }

    public static boolean cancelBooking(int roomNumber) {
        Booking removeBooking = null;
        for (Booking booking : bookings) {
            if (booking.getRoomNumber() == roomNumber) {
                removeBooking = booking;
                break;
            }
        }
        if (removeBooking == null) {
            return false;
        }
        bookings.remove(removeBooking);
        Room room = searchRoom(roomNumber);
        if (room != null) {
            room.setBooked(false);
        }
        FileManager.saveBookings(bookings);
        return true;
    }

    public static Booking getBooking(int roomNumber) {
        for (Booking booking : bookings) {
            if (booking.getRoomNumber() == roomNumber) {
                return booking;
            }
        }
        return null;
    }

    public static boolean isRoomBooked(int roomNumber) {
        Room room = searchRoom(roomNumber);
        if (room == null) {
            return false;
        }
        return room.isBooked();
    }

    public static ArrayList<Room> getAvailableRooms() {
        ArrayList<Room> availableRooms = new ArrayList<>();
        for (Room room : rooms) {
            if (!room.isBooked()) {
                availableRooms.add(room);
            }
        }
        return availableRooms;
    }

    public static ArrayList<Room> getRoomsByCategory(String category) {
        ArrayList<Room> categoryRooms = new ArrayList<>();
        for (Room room : rooms) {
            if (room.getCategory().equalsIgnoreCase(category)) {
                categoryRooms.add(room);
            }
        }
        return categoryRooms;
    }

    public static double getRoomPrice(int roomNumber) {
        Room room = searchRoom(roomNumber);
        if (room != null) {
            return room.getPrice();
        }
        return 0;
    }

    public static String getRoomCategory(int roomNumber) {
        Room room = searchRoom(roomNumber);
        if (room != null) {
            return room.getCategory();
        }
        return "";
    }
}