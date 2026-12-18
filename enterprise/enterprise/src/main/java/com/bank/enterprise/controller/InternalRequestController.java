
package com.bank.enterprise.controller;

import com.bank.enterprise.dto.InternalRequestRequestDTO;
import com.bank.enterprise.dto.InternalRequestResponseDTO;
import com.bank.enterprise.dto.RequestDecisionDTO;
import com.bank.enterprise.service.InternalRequestService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/requests")
public class InternalRequestController {

    private final InternalRequestService requestService;

    public InternalRequestController(InternalRequestService requestService) {
        this.requestService = requestService;
    }

    @PostMapping
    public InternalRequestResponseDTO createRequest(
            @Valid @RequestBody InternalRequestRequestDTO dto) {
        return requestService.createRequest(dto);
    }

    @GetMapping
    public List<InternalRequestResponseDTO> getAllRequests() {
        return requestService.getAllRequests();
    }

    @GetMapping("/{id}")
    public InternalRequestResponseDTO getRequestById(@PathVariable Long id) {
        return requestService.getRequestById(id);
    }

    @PutMapping("/{id}")
    public InternalRequestResponseDTO updateRequest(
            @PathVariable Long id,
            @Valid @RequestBody InternalRequestRequestDTO dto) {
        return requestService.updateRequest(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deleteRequest(@PathVariable Long id) {
        requestService.deleteRequest(id);
    }

    @PutMapping("/{id}/approve")
    public InternalRequestResponseDTO approveRequest(
            @PathVariable Long id,
            @Valid @RequestBody RequestDecisionDTO dto) {
        return requestService.approveRequest(id, dto);
    }

    @PutMapping("/{id}/reject")
    public InternalRequestResponseDTO rejectRequest(
            @PathVariable Long id,
            @Valid @RequestBody RequestDecisionDTO dto) {
        return requestService.rejectRequest(id, dto);
    }
}
