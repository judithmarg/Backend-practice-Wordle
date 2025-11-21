package com.example.wordleapi.mapper;

import com.example.wordleapi.dto.UserDto;
import com.example.wordleapi.entity.User;
import org.mapstruct.*;

@Mapper(componentModel = "spring", uses =  {RoleMapperHelper.class})
public interface UserMapper {
    @Mapping(source = "role.id", target = "roleId")
    UserDto toUserDto(User userEntity);

    @InheritInverseConfiguration
    @Mapping(source = "roleId", target = "role", qualifiedByName = "roleFromId")
    User toUserEntity(UserDto userDto);
}
