package com.practice.springcloud.services;

import java.util.List;

import com.practice.springcloud.entities.Patient;

public interface PatientService {
	public Patient save(Patient patient);
	public Patient update(Patient patient);
	public void delete(Patient patient);
	public Patient findById(Long id);
	public List<Patient> findAll();
	public Patient findByPatientname(String patientName);
}
