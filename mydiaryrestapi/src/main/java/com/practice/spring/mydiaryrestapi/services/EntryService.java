package com.practice.spring.mydiaryrestapi.services;

import java.util.List;

import com.practice.spring.mydiaryrestapi.entities.Entry;

public interface EntryService {
	public Entry save(Entry entry);
	public Entry update(Entry entry);
	public void delete(Entry entry);
	public Entry findById(Long id);
	 public List<Entry> findByUserId(Long userId);
	public List<Entry> findAll();
}
