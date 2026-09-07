package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entities.Empleado;

public interface EmployeeRepository extends JpaRepository <Empleado, Integer>{

}
