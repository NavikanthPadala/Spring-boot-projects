package com.practice.springcloud.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.practice.springcloud.entities.Doctor;
import com.practice.springcloud.repositories.DoctorRepository;

@Service
public class DoctorServiceImpl implements DoctorService {

	@Autowired
	private DoctorRepository doctorRepository;
	
	public DoctorRepository getDoctorRepository() {
		return doctorRepository;
	}

	public void setDoctorRepository(DoctorRepository doctorRepository) {
		this.doctorRepository = doctorRepository;
	}

	@Override
	public Doctor save(Doctor doctor) {
		// TODO Auto-generated method stub
		return doctorRepository.save(doctor);
	}

	@Override
	public Doctor update(Doctor doctor) {
		// TODO Auto-generated method stub
		return doctorRepository.save(doctor);
	}

	@Override
	public void delete(Doctor doctor) {
		// TODO Auto-generated method stub
		doctorRepository.delete(doctor);
		
	}

	@Override
	public Doctor findById(Long id) {
		// TODO Auto-generated method stub
		return doctorRepository.findById(id).get();
	}

	@Override
	public List<Doctor> findAll() {
		// TODO Auto-generated method stub
		return doctorRepository.findAll();
	}

	@Override
	public List<Doctor> findByPatientId(Long patientid) {
		// TODO Auto-generated method stub
		return doctorRepository.findByPatientid(patientid);
	}

	@Override
	public Doctor findByDoctorname(String doctorname) {
		// TODO Auto-generated method stub
		return doctorRepository.findByName(doctorname);
	}

}
