package com.example.usermanagement.agents.dto;

import com.example.usermanagement.agents.model.enumeration.RoleName;

public class RoleDto {
    private RoleName name;

    public RoleDto() {
    }

    public RoleDto(RoleName name) {
        this.name = name;
    }

    public RoleName getName() {
        return name;
    }

    public void setName(RoleName name) {
        this.name = name;
    }
}
