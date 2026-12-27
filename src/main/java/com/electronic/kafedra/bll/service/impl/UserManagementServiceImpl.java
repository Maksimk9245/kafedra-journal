package com.electronic.kafedra.bll.service.impl;

import com.electronic.kafedra.bll.dto.UserDto;
import com.electronic.kafedra.bll.service.UserManagementService;
import com.electronic.kafedra.dal.entity.Role;
import com.electronic.kafedra.dal.entity.User;
import com.electronic.kafedra.dal.uow.UnitOfWork;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserManagementServiceImpl implements UserManagementService {

    private final UnitOfWork uow;

    public UserManagementServiceImpl(UnitOfWork uow) {
        this.uow = uow;
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserDto> getUsers() {
        return uow.users().findAll().stream()
                .map(this::toDto)
                .toList();
    }

    @Override
    public UserDto changeRole(Long userId, Role role) {
        User user = uow.users().findById(userId);
        user.setRole(role);
        return toDto(uow.users().save(user));
    }

    private UserDto toDto(User user) {
        return new UserDto(user.getId(), user.getUsername(), user.getRole());
    }
}
