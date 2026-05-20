package com.example.medicine.service;

import com.example.medicine.entity.Donation;
import com.example.medicine.entity.MedicineRequest;
import com.example.medicine.repository.DonationRepository;
import com.example.medicine.repository.MedicineRequestRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicineService {
  private final DonationRepository donationRepository;
  private final MedicineRequestRepository requestRepository;

  public MedicineService(DonationRepository donationRepository, MedicineRequestRepository requestRepository) {
    this.donationRepository = donationRepository;
    this.requestRepository = requestRepository;
  }

  public Donation saveDonation(Donation donation) {
    return donationRepository.save(donation);
  }

  public List<Donation> getAllDonations() {
    return donationRepository.findAll();
  }

  public MedicineRequest saveRequest(MedicineRequest request) {
    return requestRepository.save(request);
  }

  public List<MedicineRequest> getAllRequests() {
    return requestRepository.findAll();
  }
}
