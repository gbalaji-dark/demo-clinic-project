package com.example.democlinicproject.dao;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.democlinicproject.model.*;

public interface AppointmentRepo  extends JpaRepository<Appointment,Long>{

}
