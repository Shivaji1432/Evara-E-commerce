package com.demo.service;

import com.demo.model.Role;
import java.util.List;

public interface RoleService {

    // Fetch a role by its ID
    Role getRoleById(int id);

    // Fetch a role by its name (e.g., "ADMIN" or "USER")
    Role getRoleByName(String roleName);

    // Fetch all roles (optional, useful for admin dropdown)
    List<Role> getAllRoles();
}
