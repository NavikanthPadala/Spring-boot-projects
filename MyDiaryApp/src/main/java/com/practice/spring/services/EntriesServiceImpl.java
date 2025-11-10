package com.practice.spring.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.practice.spring.entities.Entries;
import com.practice.spring.repositories.EntriesRepository;

@Service
public class EntriesServiceImpl implements EntriesService {

	@Autowired
	private EntriesRepository entriesRepository;

	public EntriesRepository getEntriesRepository() {
		return entriesRepository;
	}

	public void setEntriesRepository(EntriesRepository entriesRepository) {
		this.entriesRepository = entriesRepository;
	}

	@Override
	public void saveEmp(Entries entries) {
		entriesRepository.save(entries);
	}

	@Override
	public void updateEmp(Entries entries) {
		entriesRepository.save(entries);
		
	}

	@Override
	public void deleteEmp(Entries entries) {
		entriesRepository.delete(entries);
		
	}

	@Override
	public Entries findById(Long id) {
		return entriesRepository.findById(id).get();
	}

	@Override
	public List<Entries> findAll() {
		return entriesRepository.findAll();
	}

	@Override
	public List<Entries> findByUserId(Long userId) {
		
		return entriesRepository.findByUserid(userId);
	}

}
