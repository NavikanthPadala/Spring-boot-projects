package com.practice.spring.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.practice.spring.entities.Entries;
@Repository
public interface EntriesRepository extends JpaRepository<Entries, Long> {
	/*
	 * public Entries save(Entries entries); public void delete(Entries entries);
	 * public Optional<Entries> findById(Long id); public List<Entries> findAll();
	 */
	public  List<Entries> findByUserid(Long userid);
	
}
