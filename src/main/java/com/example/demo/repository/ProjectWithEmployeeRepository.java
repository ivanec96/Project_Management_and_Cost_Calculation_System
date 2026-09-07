package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entities.ProyectoConEmpleado;



public interface ProjectWithEmployeeRepository extends JpaRepository <ProyectoConEmpleado, Integer> {

}
