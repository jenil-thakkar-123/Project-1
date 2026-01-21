package model;

import java.sql.Date;

public class EventBooking {
    private int id;
    private int customerId;
    private int eid;
    private String eventName;
    private Date bookingDate;
    private String status;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public int getEid() { return eid; }
    public void setEid(int eid) { this.eid = eid; }

    public String getEventName() { return eventName; }
    public void setEventName(String eventName) { this.eventName = eventName; }

    public Date getBookingDate() { return bookingDate; }
    public void setBookingDate(Date bookingDate) { this.bookingDate = bookingDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
