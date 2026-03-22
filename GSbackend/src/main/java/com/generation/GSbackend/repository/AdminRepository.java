package com.generation.GSbackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.generation.GSbackend.model.Admin;

public interface AdminRepository extends JpaRepository<Admin, Integer>{

    Admin findByUsername(String username);

}
