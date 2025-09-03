package com.project.event.service;


import com.project.event.entity.Admin;
import com.project.event.repo.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    public boolean authenticateAdmin(String adminName, String password) {
        Optional<Admin> adminOpt = adminRepository.findByAdminName(adminName);

        if (adminOpt.isPresent()) {
            Admin admin = adminOpt.get();
            return admin.getPassword().equals(password); // direct compare (use hashing in real apps)
        }
        return false;
    }
}
