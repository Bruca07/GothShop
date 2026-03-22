package com.generation.GSbackend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.generation.GSbackend.dto.AdminDTO;
import com.generation.GSbackend.dto.LoginDTO;
import com.generation.GSbackend.dto.TokenDTO;
import com.generation.GSbackend.mapper.AdminMapper;
import com.generation.GSbackend.model.Admin;
import com.generation.GSbackend.repository.AdminRepository;
import com.generation.GSbackend.security.JwtService;

@Service
public class AdminService {

    @Autowired
    AdminRepository adminRepo;

    @Autowired
    AdminMapper mapper;

    @Autowired
    private PasswordHasher passwordHasher;

    @Autowired
    private JwtService jwtService;

    public AdminDTO findByUsername(String username) {
        return mapper.toDTO(adminRepo.findByUsername(username));
    }

    public AdminDTO save(AdminDTO dto) {
        return mapper.toDTO(adminRepo.save(mapper.toEntity(dto)));
    }

    public AdminDTO findById(int id) {
        return mapper.toDTO(adminRepo.findById(id).orElse(null));
    }

    public TokenDTO login(LoginDTO loginDTO) {
        // cerco l'admin nel database
        Admin admin = adminRepo.findByUsername(loginDTO.getUsername());
        if (admin == null) {
            throw new RuntimeException("Admin not found");
        }
        // verifico la password
        if (!passwordHasher.toHash(loginDTO.getPassword()).equals(admin.getPassword())) {
            throw new RuntimeException("Invalid password");
        }
        // genero e restituisco il token
        return new TokenDTO(jwtService.generateToken(admin));
    }
}