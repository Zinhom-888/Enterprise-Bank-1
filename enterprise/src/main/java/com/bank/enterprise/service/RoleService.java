
package com.bank.enterprise.service;

import com.bank.enterprise.dto.RoleRequestDTO;
import com.bank.enterprise.dto.RoleResponseDTO;

import java.util.List;

public interface RoleService {

    RoleResponseDTO createRole(RoleRequestDTO roleDTO);

    List<RoleResponseDTO> getAllRoles();

    RoleResponseDTO getRoleById(Long id);

    RoleResponseDTO updateRole(Long id, RoleRequestDTO roleDTO);

    void deleteRole(Long id);
}
