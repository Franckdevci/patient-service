package com.franck.patient_service.domain.repository;

import com.franck.patient_service.domain.model.Patient;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PatientRepository {

    Patient save(Patient patient);
    Optional<Patient> findById(UUID id);
    List<Patient> findAll();
    void deleteById(UUID id);
}
