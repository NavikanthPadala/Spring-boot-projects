package com.practice.spring.mydiaryrestapi.entities;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="entries")
public class Entry {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date date;
	private String description;
	private Long userid;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Date getDate() {
		return date;
	}
	public void setDate(Date date) {
		this.date = date;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Long getUserid() {
		return userid;
	}
	public void setUserid(Long userid) {
		this.userid = userid;
	}
	public Entry(Long id, Date date, String description, Long userid) {
		super();
		this.id = id;
		this.date = date;
		this.description = description;
		this.userid = userid;
	}
	@Override
	public String toString() {
		return "Entries [it=" + id + ", date=" + date + ", description=" + description + ", userid=" + userid
				+ ", getIt()=" + getId() + ", getDate()=" + getDate() + ", getDescription()=" + getDescription()
				+ ", getUserid()=" + getUserid() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode()
				+ ", toString()=" + super.toString() + "]";
	}
	
	public Entry() {}
}
