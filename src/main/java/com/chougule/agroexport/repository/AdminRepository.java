package com.chougule.agroexport.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.chougule.agroexport.entity.Admin;

public interface AdminRepository extends JpaRepository<Admin, Long> {

    Admin findByUsernameAndPassword(String username, String password);

}