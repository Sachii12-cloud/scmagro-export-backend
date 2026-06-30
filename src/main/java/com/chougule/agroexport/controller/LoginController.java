package com.chougule.agroexport.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.chougule.agroexport.entity.Admin;
import com.chougule.agroexport.repository.AdminRepository;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
public class LoginController {

    @Autowired
    private AdminRepository adminRepository;

    @PostMapping("/login")
    public String login(@RequestBody Admin admin) {

        Admin user = adminRepository.findByUsernameAndPassword(
                admin.getUsername(),
                admin.getPassword());

        if (user != null) {
            return "Login Success";
        }

        return "Invalid Username or Password";
    }
}