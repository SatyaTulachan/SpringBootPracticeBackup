package model;

public abstract class Hall {
    private String hallId;
    private String hallName;
    private int capacity;
    private double ratePerHour;
    private String status;
    private String startDateTime;
    private String endDateTime;
    private String remarks;

    public Hall(String hallId, String hallName, int capacity, double ratePerHour) {
        this.hallId        = hallId;
        this.hallName      = hallName;
        this.capacity      = capacity;
        this.ratePerHour   = ratePerHour;
        this.status        = "Available";
        this.startDateTime = "";
        this.endDateTime   = "";
        this.remarks       = "";
    }

    public abstract String getHallType();

    public double calculateCost(int hours) { return ratePerHour * hours; }

    public String getHallId()        { return hallId; }
    public String getHallName()      { return hallName; }
    public int getCapacity()         { return capacity; }
    public double getRatePerHour()   { return ratePerHour; }
    public String getStatus()        { return status; }
    public String getStartDateTime() { return startDateTime; }
    public String getEndDateTime()   { return endDateTime; }
    public String getRemarks()       { return remarks; }

    public void setHallName(String hallName)       { this.hallName = hallName; }
    public void setStatus(String status)           { this.status = status; }
    public void setStartDateTime(String start)     { this.startDateTime = start; }
    public void setEndDateTime(String end)         { this.endDateTime = end; }
    public void setRemarks(String remarks)         { this.remarks = remarks; }

    public String toFileString() {
        return hallId + "," + hallName + "," + getHallType() + "," + capacity + ","
                + ratePerHour + "," + status + "," + startDateTime + "," + endDateTime + "," + remarks;
    }
}