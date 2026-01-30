package VO;

import java.sql.Timestamp;

public class userVO {
	private String user_id;

	private String user_password;
	private String user_email;
	private String user_address;
	private String user_rank;
	private String user_phonernumber;
	private String user_active;
	private Timestamp user_modifyDate;
	private Timestamp user_date;
	private Timestamp user_modify_date;
	public String getUser_id() {
		return user_id;
	}
	public void setUser_id(String user_id) {
		this.user_id = user_id;
	}
	public String getUser_password() {
		return user_password;
	}
	public void setUser_password(String user_password) {
		this.user_password = user_password;
	}
	public String getUser_email() {
		return user_email;
	}
	public void setUser_email(String user_email) {
		this.user_email = user_email;
	}
	public String getUser_address() {
		return user_address;
	}
	public void setUser_address(String user_address) {
		this.user_address = user_address;
	}
	public String getUser_rank() {
		return user_rank;
	}
	public void setUser_rank(String user_rank) {
		this.user_rank = user_rank;
	}
	public String getUser_phonernumber() {
		return user_phonernumber;
	}
	public void setUser_phonernumber(String user_phonernumber) {
		this.user_phonernumber = user_phonernumber;
	}
	public String getUser_active() {
		return user_active;
	}
	public void setUser_active(String user_active) {
		this.user_active = user_active;
	}
	public Timestamp getUser_modifyDate() {
		return user_modifyDate;
	}
	public void setUser_modifyDate(Timestamp user_modifyDate) {
		this.user_modifyDate = user_modifyDate;
	}
	public Timestamp getUser_date() {
		return user_date;
	}
	public void setUser_date(Timestamp user_date) {
		this.user_date = user_date;
	}
	public Timestamp getUser_modify_date() {
		return user_modify_date;
	}
	public void setUser_modify_date(Timestamp user_modify_date) {
		this.user_modify_date = user_modify_date;
	}

}
