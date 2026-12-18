
package com.bank.enterprise.service;

import com.bank.enterprise.dto.RoleRequestDTO;
import com.bank.enterprise.dto.RoleResponseDTO;
import com.bank.enterprise.entity.Role;
import com.bank.enterprise.repository.RoleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    public RoleServiceImpl(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public RoleResponseDTO createRole(RoleRequestDTO dto) {

        Role role = new Role(
                dto.getName(),
                dto.getDescription()
        );

        Role saved = roleRepository.save(role);

        return mapToResponseDTO(saved);
    }

    @Override
    public List<RoleResponseDTO> getAllRoles() {

        return roleRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    @Override
    public RoleResponseDTO getRoleById(Long id) {

        Role role = roleRepository.findById(id).orElse(null);

        if (role == null) {
            return null;
        }

        return mapToResponseDTO(role);
    }

    @Override
    public RoleResponseDTO updateRole(Long id, RoleRequestDTO dto) {

        Role existing = roleRepository.findById(id).orElse(null);

        if (existing == null) {
            return null;
        }

        existing.setName(dto.getName());
        existing.setDescription(dto.getDescription());

        Role updated = roleRepository.save(existing);

        return mapToResponseDTO(updated);
    }

    @Override
    public void deleteRole(Long id) {
        roleRepository.deleteById(id);
    }

    private RoleResponseDTO mapToResponseDTO(Role role) {

        return new RoleResponseDTO(
                role.getRoleId(),
                role.getName(),
                role.getDescription()
        );
    }
}
