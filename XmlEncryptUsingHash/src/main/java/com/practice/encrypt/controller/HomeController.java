package com.practice.encrypt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.practice.encrypt.entity.HashResponse;
import com.practice.encrypt.service.HashService;

@RestController
@RequestMapping("/api")
public class HomeController {

    @Autowired
    private HashService hashService;

    @PostMapping(
    	    value = "/generateHash",
    	    consumes = "application/xml",
    	    produces = "application/json"
    	)
    	public HashResponse generateHash(@RequestBody String xmlData) {

    	    return hashService.processXml(xmlData);
    	}
}