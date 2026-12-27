package com.electronic.kafedra.bll.service;

import com.electronic.kafedra.bll.dto.UserDto;
import com.electronic.kafedra.dal.entity.Role;

import java.util.List;

public interface UserManagementService {
    List<UserDto> getUsers();

    UserDto changeRole(Long userId, Role role);
}
