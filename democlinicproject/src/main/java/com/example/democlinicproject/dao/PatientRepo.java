package com.example.democlinicproject.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.democlinicproject.model.*;

public interface PatientRepo  extends JpaRepository<Patient, Long>{

}
