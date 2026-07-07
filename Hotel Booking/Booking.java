import java.io.Serializable;

public class Booking implements Serializable {

    private String customerName;
    private int roomNumber;
    private String roomCategory;
    private double amount;
    private String checkInDate;
    private String checkOutDate;
    private String paymentStatus;

    public Booking(String customerName,
                   int roomNumber,
                   String roomCategory,
                   double amount) {
        this(customerName, roomNumber, roomCategory, amount, "N/A", "N/A", "Pending");
    }

    public Booking(String customerName,
                   int roomNumber,
                   String roomCategory,
                   double amount,
                   String checkInDate,
                   String checkOutDate,
                   String paymentStatus) {

        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.roomCategory = roomCategory;
        this.amount = amount;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.paymentStatus = paymentStatus;

    }

    public String getCustomerName() {
        return customerName;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getRoomCategory() {
        return roomCategory;
    }

    public double getAmount() {
        return amount;
    }

    public String getCheckInDate() {
        return checkInDate;
    }

    public String getCheckOutDate() {
        return checkOutDate;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public void setRoomCategory(String roomCategory) {
        this.roomCategory = roomCategory;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setCheckInDate(String checkInDate) {
        this.checkInDate = checkInDate;
    }

    public void setCheckOutDate(String checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    @Override
    public String toString() {

        return customerName + ","
                + roomNumber + ","
                + roomCategory + ","
                + amount + ","
                + checkInDate + ","
                + checkOutDate + ","
                + paymentStatus;

    }

}