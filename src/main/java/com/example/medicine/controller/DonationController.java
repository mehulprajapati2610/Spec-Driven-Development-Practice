package com.example.medicine.controller;

import com.example.medicine.entity.Donation;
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
@RequestMapping("/api/donations")
public class DonationController {
  private final MedicineService medicineService;

  public DonationController(MedicineService medicineService) {
    this.medicineService = medicineService;
  }

  @PreAuthorize("isAuthenticated()")
  @PostMapping
  public ResponseEntity<Donation> donate(@RequestBody @Valid Donation donation) {
    return ResponseEntity.ok(medicineService.saveDonation(donation));
  }

  @PreAuthorize("isAuthenticated()")
  @GetMapping
  public ResponseEntity<List<Donation>> listDonations() {
    return ResponseEntity.ok(medicineService.getAllDonations());
  }
}
