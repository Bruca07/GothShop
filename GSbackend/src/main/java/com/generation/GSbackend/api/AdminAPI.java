package com.generation.GSbackend.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.generation.GSbackend.dto.AdminDTO;
import com.generation.GSbackend.dto.LoginDTO;
import com.generation.GSbackend.dto.TokenDTO;
import com.generation.GSbackend.service.AdminService;
import com.generation.GSbackend.service.PasswordHasher;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/admins")
public class AdminAPI {

    @Autowired
    AdminService adminService;

    @Autowired
    PasswordHasher passwordHasher;

    @PostMapping("/login")

    public TokenDTO login(@RequestBody LoginDTO loginDTO) {
        return adminService.login(loginDTO);
    }
    @PostMapping("/register")
   public ResponseEntity<Object> register(@RequestBody AdminDTO dto) {
    try {
        dto.setPassword(passwordHasher.toHash(dto.getPassword()));
        return ResponseEntity.status(201).body(adminService.save(dto));
    } catch (Exception e) {
        return ResponseEntity.status(400).body(e.getMessage());
    }
}
    

}
