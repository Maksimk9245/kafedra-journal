package com.electronic.kafedra.pl.controller;

import com.electronic.kafedra.bll.service.GradeService;
import com.electronic.kafedra.pl.mapper.UiMapper;
import com.electronic.kafedra.pl.security.JwtCurrentUserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;

@SpringJUnitConfig(GradeControllerSecurityTest.TestConfig.class)
class GradeControllerSecurityTest {

    @Autowired
    private GradeController gradeController;

    @Test
    @WithMockUser(roles = "STUDENT")
    void getGradesForStudent_whenCallerIsStudent_shouldDenyAccess() {
        assertThrows(AccessDeniedException.class,
                () -> gradeController.getByStudent(42L));
    }

    @Configuration
    @EnableMethodSecurity
    static class TestConfig {
        @Bean
        GradeController gradeController(
                GradeService gradeService,
                UiMapper uiMapper,
                JwtCurrentUserService currentUserService) {
            return new GradeController(gradeService, uiMapper, currentUserService);
        }

        @Bean
        GradeService gradeService() {
            return mock(GradeService.class);
        }

        @Bean
        UiMapper uiMapper() {
            return mock(UiMapper.class);
        }

        @Bean
        JwtCurrentUserService currentUserService() {
            return mock(JwtCurrentUserService.class);
        }
    }
}
