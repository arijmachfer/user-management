package com.example.usermanagement.agents.mapper;

import com.example.usermanagement.agents.dto.AgentDto;
import com.example.usermanagement.agents.dto.RoleDto;
import com.example.usermanagement.agents.model.Agent;
import com.example.usermanagement.agents.model.Role;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface AgentMapper {

    AgentDto toDto(Agent entity);

    Agent toEntity(AgentDto dto);

    default RoleDto toRoleDto(Role role) {
        if (role == null) return null;
        return new RoleDto(role.getName());
    }

    default Role toRole(RoleDto dto) {
        if (dto == null) return null;
        return new Role(dto.getName());
    }

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateFromDto(AgentDto dto, @MappingTarget Agent entity);
}
