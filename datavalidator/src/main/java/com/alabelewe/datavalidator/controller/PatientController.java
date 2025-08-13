package com.alabelewe.datavalidator.controller;


import com.alabelewe.datavalidator.payload.PatientRequest;
import com.alabelewe.datavalidator.payload.PatientResponse;
import com.alabelewe.datavalidator.services.PatientService;
import com.alabelewe.datavalidator.validation.validationgroup.OnCreate;
import com.alabelewe.datavalidator.validation.validationgroup.OnUpdate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
public class PatientController {

    @Autowired
    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }


    @GetMapping
    public List<PatientResponse> getAllPatients() {
        return patientService.getAllPatiencts();
    }

    @GetMapping("/{id}")
    public PatientResponse getPatientById(@PathVariable("id") Long id) {
        return patientService.getPatientById(id);
    }

    @PostMapping
    public PatientResponse createPatient(@Validated(OnCreate.class) @RequestBody PatientRequest patientRequest) {
        return patientService.createPatient(patientRequest);
    }

    @PutMapping("/{id}")
    public PatientResponse updatePatient(@PathVariable("id") Long id, @Validated(OnUpdate.class) @RequestBody PatientRequest patientRequest) {
        return patientService.updatePatient(patientRequest, id);
    }




}
