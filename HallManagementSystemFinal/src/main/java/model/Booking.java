package model;

public class Booking {
    private String bookingId;
    private String customerId;
    private String customerName;
    private String hallId;
    private String hallName;
    private String hallType;
    private String bookingDate;
    private String startTime;
    private String endTime;
    private double totalCost;
    private String status;

    public Booking(String bookingId, String customerId, String customerName,
                   String hallId, String hallName, String hallType,
                   String bookingDate, String startTime, String endTime,
                   double totalCost, String status) {
        this.bookingId    = bookingId;
        this.customerId   = customerId;
        this.customerName = customerName;
        this.hallId       = hallId;
        this.hallName     = hallName;
        this.hallType     = hallType;
        this.bookingDate  = bookingDate;
        this.startTime    = startTime;
        this.endTime      = endTime;
        this.totalCost    = totalCost;
        this.status       = status;
    }

    public String getBookingId()    { return bookingId; }
    public String getCustomerId()   { return customerId; }
    public String getCustomerName() { return customerName; }
    public String getHallId()       { return hallId; }
    public String getHallName()     { return hallName; }
    public String getHallType()     { return hallType; }
    public String getBookingDate()  { return bookingDate; }
    public String getStartTime()    { return startTime; }
    public String getEndTime()      { return endTime; }
    public double getTotalCost()    { return totalCost; }
    public String getStatus()       { return status; }

    public void setStatus(String status) { this.status = status; }

    public String toFileString() {
        return bookingId + "," + customerId + "," + customerName + "," + hallId + ","
                + hallName + "," + hallType + "," + bookingDate + "," + startTime + ","
                + endTime + "," + totalCost + "," + status;
    }
}