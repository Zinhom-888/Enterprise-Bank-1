
package com.bank.enterprise.service;

import com.bank.enterprise.dto.InternalRequestRequestDTO;
import com.bank.enterprise.dto.InternalRequestResponseDTO;
import com.bank.enterprise.dto.RequestDecisionDTO;

import java.util.List;

public interface InternalRequestService {

    InternalRequestResponseDTO createRequest(InternalRequestRequestDTO requestDTO);

    List<InternalRequestResponseDTO> getAllRequests();

    InternalRequestResponseDTO getRequestById(Long id);

    InternalRequestResponseDTO updateRequest(
            Long id, InternalRequestRequestDTO requestDTO);

    void deleteRequest(Long id);

    InternalRequestResponseDTO approveRequest(Long id, RequestDecisionDTO dto);

    InternalRequestResponseDTO rejectRequest(Long id, RequestDecisionDTO dto);
}
