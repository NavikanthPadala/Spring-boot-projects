package com.practice.spring.mydiaryrestapi.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.practice.spring.mydiaryrestapi.entities.Entry;
import com.practice.spring.mydiaryrestapi.repositories.EntryRepository;

@Service
public class EntryServiceImpl implements EntryService {

	@Autowired
	private EntryRepository entryRepository;

	public EntryRepository getEntryRepository() {
		return entryRepository;
	}

	public void setEntryRepository(EntryRepository entryRepository) {
		this.entryRepository = entryRepository;
	}

	@Override
	public Entry save(Entry entry) {
		return entryRepository.save(entry);
	}

	@Override
	public Entry update(Entry entry) {
		return entryRepository.save(entry);
		
	}

	@Override
	public void delete(Entry entry) {
		entryRepository.delete(entry);
		
	}

	@Override
	public Entry findById(Long id) {
		return entryRepository.findById(id).get();
	}

	@Override
	public List<Entry> findAll() {
		return entryRepository.findAll();
	}

	@Override
	public List<Entry> findByUserId(Long userId) {
		
		return entryRepository.findByUserid(userId);
	}

}
