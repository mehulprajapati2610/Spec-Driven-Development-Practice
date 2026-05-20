package com.example.medicine.controller;

import com.example.medicine.entity.MedicineRequest;
import com.example.medicine.service.MedicineService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/requests")
public class RequestController {
  private final MedicineService medicineService;

  public RequestController(MedicineService medicineService) {
    this.medicineService = medicineService;
  }

  @PreAuthorize("isAuthenticated()")
  @PostMapping
  public ResponseEntity<MedicineRequest> createRequest(@RequestBody @Valid MedicineRequest request) {
    return ResponseEntity.ok(medicineService.saveRequest(request));
  }

  @PreAuthorize("isAuthenticated()")
  @GetMapping
  public ResponseEntity<List<MedicineRequest>> listRequests() {
    return ResponseEntity.ok(medicineService.getAllRequests());
  }
}
