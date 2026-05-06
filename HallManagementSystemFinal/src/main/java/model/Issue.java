package model;

public class Issue {
    private String issueId;
    private String customerId;
    private String customerName;
    private String hallId;
    private String hallName;
    private String description;
    private String status;
    private String assignedSchedulerId;

    public Issue(String issueId, String customerId, String customerName,
                 String hallId, String hallName, String description) {
        this.issueId              = issueId;
        this.customerId           = customerId;
        this.customerName         = customerName;
        this.hallId               = hallId;
        this.hallName             = hallName;
        this.description          = description;
        this.status               = "In Progress";
        this.assignedSchedulerId  = "";
    }

    public String getIssueId()             { return issueId; }
    public String getCustomerId()          { return customerId; }
    public String getCustomerName()        { return customerName; }
    public String getHallId()              { return hallId; }
    public String getHallName()            { return hallName; }
    public String getDescription()         { return description; }
    public String getStatus()              { return status; }
    public String getAssignedSchedulerId() { return assignedSchedulerId; }

    public void setStatus(String status)                   { this.status = status; }
    public void setAssignedSchedulerId(String schedulerId) { this.assignedSchedulerId = schedulerId; }

    public String toFileString() {
        return issueId + "," + customerId + "," + customerName + "," + hallId + ","
                + hallName + "," + description + "," + status + "," + assignedSchedulerId;
    }
}