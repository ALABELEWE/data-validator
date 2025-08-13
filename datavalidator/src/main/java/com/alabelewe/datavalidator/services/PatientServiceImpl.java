package com.alabelewe.datavalidator.services;

import com.alabelewe.datavalidator.model.Patient;
import com.alabelewe.datavalidator.payload.PatientRequest;
import com.alabelewe.datavalidator.payload.PatientResponse;
import com.alabelewe.datavalidator.repository.PatientRepository;
import org.springframework.stereotype.Service;





import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;


import java.util.List;

import static com.alabelewe.datavalidator.payload.PatientResponse.fromEntity;

@Service
public class PatientServiceImpl implements PatientService {


    @Autowired
    private PatientRepository patientRepository;

    @Override
    public List<PatientResponse> getAllPatiencts() {

        return patientRepository.findAll().stream()
                .map(patient -> fromEntity(patient))
                .toList();
    }

    @Override
    public PatientResponse getPatientById(Long id) {

        return patientRepository.findById(id)
                .map(patient -> fromEntity(patient))
                .orElseThrow();
    }

    @Override
    public PatientResponse createPatient(PatientRequest patientRequest) {

        Patient newPatient = patientRepository.findByEmail(patientRequest.getEmail());
        if (newPatient != null) {
            throw new DuplicateKeyException("Patient with email " + patientRequest.getEmail() + " already exists");
        }

        Patient patient = patientRepository.save(patientRequest.toEntity());
        return fromEntity(patient);
    }

    @Override
    public PatientResponse updatePatient(PatientRequest patientRequest, Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow();
        patient.setFirstName(patientRequest.getFirstName());
        patient.setLastName(patientRequest.getLastName());
        patient.setAge(patientRequest.getAge());
        patient.setBirthDate(patientRequest.getBirthDate());
        patient.setBloodType(patientRequest.getBloodType());
        patient.setRegistrationDate(patientRequest.getRegistrationDate());
        patientRepository.save(patient);
        return fromEntity(patient);
    }
}

