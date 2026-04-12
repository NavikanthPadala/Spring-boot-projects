package com.practice.encrypt.entity;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;

@JacksonXmlRootElement(localName = "Dbtr")
public class DbtrRequest {

	@JacksonXmlProperty(localName = "Nm")
	private String Nm;

	@JacksonXmlProperty(localName = "AccNo")
	private String AccNo;

	@JacksonXmlProperty(localName = "Acc_Type")
	private String Acc_Type;

	@JacksonXmlProperty(localName = "Cons_Ref_No")
	private String Cons_Ref_No;

	@JacksonXmlProperty(localName = "Phone")
	private String Phone;

	@JacksonXmlProperty(localName = "Mobile")
	private String Mobile;

	@JacksonXmlProperty(localName = "Email")
	private String Email;

	@JacksonXmlProperty(localName = "Pan")
	private String Pan;

	public DbtrRequest() {
	}

	// Getters & Setters
	public String getNm() {
		return Nm;
	}

	public void setNm(String nm) {
		Nm = nm;
	}

	public String getAccNo() {
		return AccNo;
	}

	public void setAccNo(String accNo) {
		AccNo = accNo;
	}

	public String getAcc_Type() {
		return Acc_Type;
	}

	public void setAcc_Type(String acc_Type) {
		Acc_Type = acc_Type;
	}

	public String getCons_Ref_No() {
		return Cons_Ref_No;
	}

	public void setCons_Ref_No(String cons_Ref_No) {
		Cons_Ref_No = cons_Ref_No;
	}

	public String getPhone() {
		return Phone;
	}

	public void setPhone(String phone) {
		Phone = phone;
	}

	public String getMobile() {
		return Mobile;
	}

	public void setMobile(String mobile) {
		Mobile = mobile;
	}

	public String getEmail() {
		return Email;
	}

	public void setEmail(String email) {
		Email = email;
	}

	public String getPan() {
		return Pan;
	}

	public void setPan(String pan) {
		Pan = pan;
	}
}