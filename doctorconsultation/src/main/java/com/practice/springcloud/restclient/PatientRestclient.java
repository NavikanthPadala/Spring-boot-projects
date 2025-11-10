package com.practice.springcloud.restclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.practice.springcloud.dto.Patient;

@FeignClient("gatewayservice")
public interface PatientRestclient {
	@GetMapping("/patientregistration/patients/{id}")
	public Patient getPatientDetails(@PathVariable("id") long id);
}
