package com.example.medicine.repository;

import com.example.medicine.entity.MedicineRequest;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MedicineRequestRepository extends MongoRepository<MedicineRequest, String> {
}
