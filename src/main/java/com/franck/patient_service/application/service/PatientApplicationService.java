package com.franck.patient_service.application.service;

import com.franck.patient_service.application.dto.PatientRequest;
import com.franck.patient_service.application.dto.PatientResponse;
import com.franck.patient_service.domain.model.Patient;
import com.franck.patient_service.domain.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PatientApplicationService {

    private final PatientRepository patientRepository;

    @Transactional
    public PatientResponse register(PatientRequest request) {
        Patient patient = new Patient(request.firstName(), request.lastName(), request.email());
        Patient saved = patientRepository.save(patient);
        return toResponse(saved);
    }

    public PatientResponse findById(UUID id) {
        return patientRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new IllegalArgumentException("Patient not found: " + id));
    }

    public List<PatientResponse> findAll() {
        return patientRepository.findAll().stream().map(this::toResponse).toList();
    }

    private PatientResponse toResponse(Patient p) {
        return new PatientResponse(p.getId(), p.getFirstName(), p.getLastName(), p.getEmail());
    }
}
