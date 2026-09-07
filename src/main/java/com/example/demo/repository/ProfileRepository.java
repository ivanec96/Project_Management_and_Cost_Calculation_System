package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entities.Perfil;

public interface ProfileRepository  extends JpaRepository <Perfil, Integer>{

}
