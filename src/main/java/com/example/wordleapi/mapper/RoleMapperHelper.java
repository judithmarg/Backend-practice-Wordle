package com.example.wordleapi.mapper;

import com.example.wordleapi.entity.Role;
import com.example.wordleapi.repository.RoleRepository;
import org.mapstruct.Named;
import org.springframework.stereotype.Component;

@Component
public class RoleMapperHelper {
    private final RoleRepository roleRepository;

    public RoleMapperHelper(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Named("roleFromId")
    public Role roleFromId(Long id) {
        if (id == null) return null;
        return roleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Role with id " + id + " not found."));
    }
}
