package com.franck.patient_service.infrastructure.persistence;

import com.franck.patient_service.domain.model.Patient;
import com.franck.patient_service.domain.repository.PatientRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface JpaPatientRepository extends JpaRepository<Patient, UUID>, PatientRepository {
}
