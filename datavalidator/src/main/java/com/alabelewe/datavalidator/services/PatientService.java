package com.alabelewe.datavalidator.services;

import com.alabelewe.datavalidator.payload.PatientRequest;
import com.alabelewe.datavalidator.payload.PatientResponse;
import jakarta.validation.Valid;

import java.util.List;

public interface PatientService {
    List<PatientResponse> getAllPatiencts();

    PatientResponse getPatientById(Long id);

    PatientResponse createPatient(PatientRequest patientRequest);

    PatientResponse updatePatient(@Valid PatientRequest patientRequest, Long id);
}