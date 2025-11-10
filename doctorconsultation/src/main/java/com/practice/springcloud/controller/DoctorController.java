package com.practice.springcloud.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.practice.springcloud.dto.Patient;
import com.practice.springcloud.entities.Doctor;
import com.practice.springcloud.restclient.PatientRestclient;
import com.practice.springcloud.services.DoctorService;

@RestController
@RequestMapping("/doctors")
public class DoctorController {
	@Autowired
	private PatientRestclient patientRestclient; 
	
	public PatientRestclient getPatientRestclient() {
		return patientRestclient;
	}

	public void setPatientRestclient(PatientRestclient patientRestclient) {
		this.patientRestclient = patientRestclient;
	}
	@Autowired
	private DoctorService doctorService;
	
	public DoctorService getDoctorService() {
		return doctorService;
	}

	public void setDoctorService(DoctorService doctorService) {
		this.doctorService = doctorService;
	}

	@GetMapping("/")
	public List<Doctor> findAllEntries() {
		List<Doctor> patients=doctorService.findAll();
		return patients;
	}
	
	@PostMapping("/")
	public Doctor insertDoctor(@RequestBody Doctor doctor) {
		
		//get patient details
		Patient patient=patientRestclient.getPatientDetails(doctor.getPatientid());
		System.out.println("patient details: "+patient.toString());
		
		Doctor savedDoctor = doctorService.save(doctor);
		return savedDoctor;
	}
	
	@PutMapping("/")
	public Doctor updateDoctor(@RequestBody Doctor doctor) {
		Doctor updateDoctor= doctorService.update(doctor);
		return updateDoctor;
	}
	
	@GetMapping("/{id}")
	public Doctor getDoctor(@PathVariable("id") long id) {
		Doctor doctor= doctorService.findById(id);
		return doctor;
	}
	@DeleteMapping("/{id}")
	public void deleteDoctor(@PathVariable("id") long id) {
		Doctor doctor=doctorService.findById(id);
		doctorService.delete(doctor);
		
	}
}
