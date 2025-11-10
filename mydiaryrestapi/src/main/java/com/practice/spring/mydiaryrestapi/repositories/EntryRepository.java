package com.practice.spring.mydiaryrestapi.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practice.spring.mydiaryrestapi.entities.Entry;

public interface EntryRepository extends JpaRepository<Entry,Long> {
	public  List<Entry> findByUserid(Long userid);
}
