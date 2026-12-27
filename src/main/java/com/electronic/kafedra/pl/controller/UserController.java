package com.electronic.kafedra.pl.controller;

import com.electronic.kafedra.bll.dto.UserDto;
import com.electronic.kafedra.bll.service.UserManagementService;
import com.electronic.kafedra.pl.model.request.ChangeUserRoleRequest;
import com.electronic.kafedra.pl.model.response.UserResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@PreAuthorize("hasRole('ADMIN')")
public class UserController {

    private final UserManagementService userManagementService;

    public UserController(UserManagementService userManagementService) {
        this.userManagementService = userManagementService;
    }

    @GetMapping
    public List<UserResponse> getUsers() {
        return userManagementService.getUsers().stream()
                .map(this::toResponse)
                .toList();
    }

    @PutMapping("/{id}/role")
    public UserResponse changeRole(
            @PathVariable Long id,
            @Valid @RequestBody ChangeUserRoleRequest request) {
        return toResponse(userManagementService.changeRole(id, request.getRole()));
    }

    private UserResponse toResponse(UserDto dto) {
        return new UserResponse(dto.getId(), dto.getUsername(), dto.getRole());
    }
}
