package com.project.demo.ai.powered.recruitment.portal.dto;



import com.project.demo.ai.powered.recruitment.portal.entity.Role;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UserDto {
    private Long id;
    private String username;
    private String email;
    private String password;
    private Role role;
}
