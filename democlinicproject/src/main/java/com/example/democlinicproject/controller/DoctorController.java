package com.example.democlinicproject.controller;
import com.example.democlinicproject.model.*;
import com.example.democlinicproject.dao.*;
import com.example.democlinicproject.controller.*;



 

import java.util.*;
 

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

@RequestMapping("/api/Doctor")

public class DoctorController {
	
	 
private final DoctorRepo dr;
		
		public DoctorController(DoctorRepo dr)
		{
			this.dr=dr;
		}
		
		@GetMapping
		public List<Doctor>getAll()
		{
			return dr.findAll();
		}
		
		@PostMapping
		public Doctor create(@RequestBody Doctor d)
		{
			return dr.save(d);
		}
		
		@DeleteMapping("/{id}")
		public void delete(@PathVariable Long id)
		{
			dr.deleteById(id);
		}
		
		@GetMapping("/{id}")
		 public Optional <Doctor>opt(@PathVariable Long id)
		 {
			 return dr.findById(id);
		 }
		
		 @PutMapping("/{id}")
		 public void update(@PathVariable Long id,@RequestBody Doctor d)
		 {
			 d.setId(id);
			 dr.save(d);
		 }

}
