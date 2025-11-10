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

import com.practice.springcloud.entities.Patient;
import com.practice.springcloud.services.PatientService;

@RestController
@RequestMapping("/patients")
public class PatientController {
	
	@Autowired
	private PatientService patientService;
	
	
	
	public PatientService getPatientService() {
		return patientService;
	}

	public void setPatientService(PatientService patientService) {
		this.patientService = patientService;
	}

	@GetMapping("/")
	public List<Patient> findAllEntries() {
		List<Patient> entries=patientService.findAll();
		return entries;
	}
	
	@PostMapping("/")
	public Patient insertPatient(@RequestBody Patient patient) {
		Patient savedPatient = patientService.save(patient);
		return savedPatient;
	}
	
	@PutMapping("/")
	public Patient updatePatient(@RequestBody Patient patient) {
		Patient updatePatient= patientService.update(patient);
		return updatePatient;
	}
	
	@GetMapping("/{id}")
	public Patient getPatient(@PathVariable("id") long id) {
		Patient patient= patientService.findById(id);
		return patient;
	}
	@DeleteMapping("/{id}")
	public void deletePatient(@PathVariable("id") long id) {
		Patient patient=patientService.findById(id);
		patientService.delete(patient);
		
	}
}
