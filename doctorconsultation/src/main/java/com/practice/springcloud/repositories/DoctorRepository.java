package com.practice.springcloud.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practice.springcloud.entities.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
	public List<Doctor> findByPatientid(Long patientId);
	public Doctor findByName(String name);
}
