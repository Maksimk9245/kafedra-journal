package com.electronic.kafedra.pl.model.request;

import com.electronic.kafedra.dal.entity.Role;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ChangeUserRoleRequest {
    @NotNull
    private Role role;
}
