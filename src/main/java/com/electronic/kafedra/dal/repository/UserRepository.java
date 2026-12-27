package com.electronic.kafedra.dal.repository;

import com.electronic.kafedra.dal.entity.User;
import com.electronic.kafedra.dal.entity.Role;

import java.util.Optional;

public interface UserRepository extends GenericRepository<User, Long> {
    Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);

    boolean existsByRole(Role role);
}
