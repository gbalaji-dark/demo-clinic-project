package com.example.democlinicproject.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
 import com.example.democlinicproject.model.*;
 import com.example.democlinicproject.dao.*;
 import com.example.democlinicproject.controller.*;
import java.util.*;

@RestController
@RequestMapping("/api/appointment")

public class AppointmentController {
	
	private final AppointmentRepo ar;
	
	public AppointmentController(AppointmentRepo ar)
	{
		this.ar=ar;
	}
	
	@GetMapping
	public List<Appointment>getAll()
	{
		return ar.findAll();
	}
	
	@PostMapping
	public Appointment create(@RequestBody Appointment a)
	{
		return ar.save(a);
	}
	
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id)
	{
		ar.deleteById(id);
	}
	@GetMapping("/{id}")
	 public Optional <Appointment>opt(@PathVariable Long id)
	 {
		 return ar.findById(id);
	 }
	
	 @PutMapping("/{id}")
	 public void update(@PathVariable Long id,@RequestBody Appointment a)
	 {
		 a.setId(id);
		 ar.save(a);
	 }


}
