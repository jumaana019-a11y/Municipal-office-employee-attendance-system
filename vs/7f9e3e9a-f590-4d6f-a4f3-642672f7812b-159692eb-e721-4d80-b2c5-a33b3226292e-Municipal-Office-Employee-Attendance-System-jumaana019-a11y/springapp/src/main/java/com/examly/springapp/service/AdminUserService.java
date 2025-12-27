package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.AdminUser;
import com.examly.springapp.repository.AdminUserRepository;

@Service
public class AdminUserService {
    @Autowired
    private AdminUserRepository adminUserRepository;

    public AdminUser save(AdminUser admin){
        return adminUserRepository.save(admin);
    }
    public AdminUser getById(Long id){
        return adminUserRepository.findById(id).orElse(null);
    }
    public AdminUser update(Long id,AdminUser admin){
        AdminUser existing=adminUserRepository.findById(id).orElse(null);
        if(existing!=null){
            existing.setUsername(admin.getUsername());
            existing.setPassword(admin.getPassword());
            return adminUserRepository.save(existing);
        }
        return null;
    }
    public List<AdminUser>getAll(){
        return adminUserRepository.findAll();
    }
}
