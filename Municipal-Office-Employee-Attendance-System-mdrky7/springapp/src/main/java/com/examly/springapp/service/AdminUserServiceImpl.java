package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.AdminUser;

public interface AdminUserServiceImpl {
    public AdminUser addAdminUser(AdminUser adminUser);
    public AdminUser getAdminById(Long id);
    public AdminUser updateAdminById(Long id, AdminUser adminUser);
    public List<AdminUser> getAllAdmins();
}

