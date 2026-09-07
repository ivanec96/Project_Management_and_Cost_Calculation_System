package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entities.Departamento;


public interface DepartmentRepository extends JpaRepository <Departamento, Integer> {

}
