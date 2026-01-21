package model;

import java.sql.Date;

public class Appointment {
	private int aid, eid, cid;
	private String image, ename, ecategory, eaddress,cname, status,email;
	private Date date;
	private long Ccontact;
	public int getAid() {
		return aid;
	}
	public void setAid(int aid) {
		this.aid = aid;
	}
	public int getEid() {
		return eid;
	}
	public void setEid(int eid) {
		this.eid = eid;
	}
	public int getCid() {
		return cid;
	}
	public void setCid(int cid) {
		this.cid = cid;
	}
	public String getImage() {
		return image;
	}
	public void setImage(String image) {
		this.image = image;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public String getEcategory() {
		return ecategory;
	}
	public void setEcategory(String ecategory) {
		this.ecategory = ecategory;
	}
	public String getEaddress() {
		return eaddress;
	}
	public void setEaddress(String eaddress) {
		this.eaddress = eaddress;
	}
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Date getDate() {
		return date;
	}
	public void setDate(Date date) {
		this.date = date;
	}
	public long getCcontact() {
		return Ccontact;
	}
	public void setCcontact(long ccontact) {
		Ccontact = ccontact;
	}
	@Override
	public String toString() {
		return "Appointment [aid=" + aid + ", eid=" + eid + ", cid=" + cid + ", image=" + image + ", ename=" + ename
				+ ", ecategory=" + ecategory + ", eaddress=" + eaddress + ", cname=" + cname + ", status=" + status
				+ ", email=" + email + ", date=" + date + ", Ccontact=" + Ccontact + "]";
	}
}
