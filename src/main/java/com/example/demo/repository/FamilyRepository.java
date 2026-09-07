package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entities.Familia;

public interface FamilyRepository  extends JpaRepository <Familia, Integer>{

}
