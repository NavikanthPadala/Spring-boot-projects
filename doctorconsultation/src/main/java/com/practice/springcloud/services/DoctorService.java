package com.practice.springcloud.services;

import java.util.List;

import com.practice.springcloud.entities.Doctor;


public interface DoctorService {
	public Doctor save(Doctor doctor);
	public Doctor update(Doctor doctor);
	public void delete(Doctor doctor);
	public Doctor findById(Long id);
	public List<Doctor> findAll();
	public List<Doctor> findByPatientId(Long patientid);
	public Doctor findByDoctorname(String doctorname);
}
