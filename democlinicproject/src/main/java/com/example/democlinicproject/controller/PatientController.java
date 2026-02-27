package com.example.democlinicproject.controller;

import com.example.democlinicproject.model.*;
import com.example.democlinicproject.dao.*;
import com.example.democlinicproject.controller.*;

import java.util.*;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/patient")
public class PatientController {
	
	private final PatientRepo pr;
	
	public PatientController(PatientRepo pr)
	{
		this.pr=pr;
	}
	
	@GetMapping
	public List<Patient>getAll()
	{
		return pr.findAll();
	}

	@GetMapping("/{id}")
	 public Optional <Patient>opt(@PathVariable Long id)
	 {
		 return pr.findById(id);
	 }
	
	
	@PostMapping
	public Patient create(@RequestBody Patient p)
	{
		return pr.save(p);
	}
	 
	
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id)
	{
		pr.deleteById(id);
	}
	
	
	 @PutMapping("/{id}")
	 public void update(@PathVariable Long id,@RequestBody Patient p)
	 {
		 p.setId(id);
		 pr.save(p);
	 }

	


}
