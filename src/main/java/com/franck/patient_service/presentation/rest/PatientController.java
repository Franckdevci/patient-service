package com.franck.patient_service.presentation.rest;

import com.franck.patient_service.application.dto.PatientRequest;
import com.franck.patient_service.application.dto.PatientResponse;
import com.franck.patient_service.application.service.PatientApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientApplicationService patientService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PatientResponse register(@Valid @RequestBody PatientRequest request) {
        return patientService.register(request);
    }

    @GetMapping("/{id}")
    public PatientResponse findById(@PathVariable UUID id) {
        return patientService.findById(id);
    }

    @GetMapping
    public List<PatientResponse> findAll() {
        return patientService.findAll();
    }
}
