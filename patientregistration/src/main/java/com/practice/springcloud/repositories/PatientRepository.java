package com.practice.springcloud.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practice.springcloud.entities.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long> {
	public Patient findByname(String patientName);
}
