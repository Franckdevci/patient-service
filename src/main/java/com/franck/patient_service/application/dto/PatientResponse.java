package com.franck.patient_service.application.dto;

import java.util.UUID;

public record PatientResponse(
        UUID id,
        String firstName,
        String lastName,
        String email
) {}
