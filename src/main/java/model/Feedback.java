package model;

public class Feedback {
    private int fid;
    private String customerName;
    private String email;
    private String eventName;
    private int rating;
    private String suggestion;
    private boolean anonymous;
	public int getFid() {
		return fid;
	}
	public void setFid(int fid) {
		this.fid = fid;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getEventName() {
		return eventName;
	}
	public void setEventName(String eventName) {
		this.eventName = eventName;
	}
	public int getRating() {
		return rating;
	}
	public void setRating(int rating) {
		this.rating = rating;
	}
	public String getSuggestion() {
		return suggestion;
	}
	public void setSuggestion(String suggestion) {
		this.suggestion = suggestion;
	}
	public boolean isAnonymous() {
		return anonymous;
	}
	public void setAnonymous(boolean anonymous) {
		this.anonymous = anonymous;
	}
	@Override
	public String toString() {
		return "Feedback [fid=" + fid + ", customerName=" + customerName + ", email=" + email + ", eventName="
				+ eventName + ", rating=" + rating + ", suggestion=" + suggestion + ", anonymous=" + anonymous + "]";
	}

    
}
