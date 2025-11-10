package com.practice.spring.services;

import java.util.List;

import com.practice.spring.entities.Entries;

public interface EntriesService {
	public void saveEmp(Entries entries);
	public void updateEmp(Entries entries);
	public void deleteEmp(Entries entries);
	public Entries findById(Long id);
	 public List<Entries> findByUserId(Long userId);
	public List<Entries> findAll();
}
