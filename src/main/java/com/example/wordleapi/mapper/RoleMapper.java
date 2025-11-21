package com.example.wordleapi.mapper;

import com.example.wordleapi.dto.RoleDto;
import com.example.wordleapi.entity.Role;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RoleMapper {
    @Mapping(source = "id", target = "id", ignore = true)
    RoleDto toDto(Role entity);
    Role toEntity(RoleDto dto);
}
