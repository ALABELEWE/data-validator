package com.alabelewe.datavalidator.payload;


import com.alabelewe.datavalidator.model.Patient;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PatientResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private Integer age;
    private String middleName;
    private List<String> preexistingConditions;
    private Boolean consentGiven;
    private Integer policyNumber;
    private LocalDate registrationDate;
    private LocalDate birthDate;
    private String bloodType;
    private String insurerId;

    public static PatientResponse fromEntity(Patient patient) {
        return PatientResponse.builder()
                .id(patient.getId())
                .firstName(patient.getFirstName())
                .lastName(patient.getLastName())
                .middleName(patient.getMiddleName())
                .email(patient.getEmail())
                .age(patient.getAge())
                .preexistingConditions(patient.getPreexistingConditions())
                .consentGiven(patient.getConsentGiven())
                .policyNumber(patient.getPolicyNumber())
                .registrationDate(patient.getRegistrationDate())
                .birthDate(patient.getBirthDate())
                .bloodType(patient.getBloodType())
                .insurerId(patient.getInsurerId())
                .build();
    }

}
