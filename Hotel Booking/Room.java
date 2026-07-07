import java.io.Serializable;

public class Room implements Serializable {

    private int roomNumber;
    private String category;
    private double price;
    private boolean booked;

    public Room(int roomNumber, String category, double price) {

        this.roomNumber = roomNumber;
        this.category = category;
        this.price = price;
        this.booked = false;

    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isBooked() {
        return booked;
    }

    public void setBooked(boolean booked) {
        this.booked = booked;
    }

    public boolean isAvailable() {
        return !booked;
    }

    public void setAvailable(boolean available) {
        this.booked = !available;
    }

    @Override
    public String toString() {

        return roomNumber + " | "
                + category + " | ₹"
                + price + " | "
                + (booked ? "Booked" : "Available");

    }

}