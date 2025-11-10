package com.practice.spring.mydiaryrestapi.controllers;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.practice.spring.mydiaryrestapi.entities.Entry;
import com.practice.spring.mydiaryrestapi.services.EntryService;

@RestController
@RequestMapping("/entries")
public class EntryController {
	@Autowired
	private EntryService entryService;
	
	
	public EntryService getEntryService() {
		return entryService;
	}


	public void setEntryService(EntryService entryService) {
		this.entryService = entryService;
	}


	@GetMapping("/")
	public List<Entry> findAllEntries() {
		
		List<Entry> entries=entryService.findAll();
		return entries;
	}
	
	@PostMapping("/")
	public Entry insertEntry(@RequestBody Entry entry) {
		Entry savedEntry = entryService.save(entry);
		return savedEntry;
	}
	
	@PutMapping("/")
	public Entry updateEntry(@RequestBody Entry entry) {
		Entry updateEntry= entryService.update(entry);
		return updateEntry;
	}
	
	@GetMapping("/{id}")
	public Entry getEntry(@PathVariable("id") long id) {
		Entry entry= entryService.findById(id);
		return entry;
	}
	@DeleteMapping("/{id}")
	public void deleteEntry(@PathVariable("id") long id) {
		Entry entry=entryService.findById(id);
		entryService.delete(entry);
		
	}
	
	@PutMapping("/{id}")
	public Entry updateEntryPath(@PathVariable("id") long id,@RequestBody Entry entry) {
		Entry entry1=entryService.findById(id);
		entry1.setDate(entry.getDate());
		entry1.setDescription(entry.getDescription());
		entry1.setUserid(entry.getUserid());
		Entry updatedEntryp=entryService.update(entry1);
		return updatedEntryp;
	}
	
	@PatchMapping("/{id}")
	public Entry patchEntryP(@PathVariable("id") long id,@RequestBody Entry entry) {
		Entry entry1=entryService.findById(id);
		
		Date date=entry.getDate();
		String desc=entry.getDescription();
		Long userid=entry.getUserid();
		
		if(date!=null) {
		entry1.setDate(date);
		}
		if(desc!=null && desc.length()>0) {
		entry1.setDescription(desc);
		}
		if(userid>0) {
		entry1.setUserid(userid);
		}
		
		Entry updatedEntryp=entryService.update(entry1);
		return updatedEntryp;
	}
	
}
