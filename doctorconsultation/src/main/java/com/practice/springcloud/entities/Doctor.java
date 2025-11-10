package com.practice.springcloud.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Doctor {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	private Long patientid;
	private String observations;
	private String medication;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Long getPatientid() {
		return patientid;
	}
	public void setPatientid(Long patientid) {
		this.patientid = patientid;
	}
	public String getObservations() {
		return observations;
	}
	public void setObservations(String observations) {
		this.observations = observations;
	}
	public String getMedications() {
		return medication;
	}
	public void setMedications(String medication) {
		this.medication = medication;
	}
	@Override
	public String toString() {
		return "Doctor [id=" + id + ", name=" + name + ", patientid=" + patientid + ", observations=" + observations
				+ ", medications=" + medication + "]";
	}
	public Doctor(Long id, String name, Long patientid, String observations, String medication) {
		super();
		this.id = id;
		this.name = name;
		this.patientid = patientid;
		this.observations = observations;
		this.medication = medication;
	}
	
	public Doctor() {}
}
