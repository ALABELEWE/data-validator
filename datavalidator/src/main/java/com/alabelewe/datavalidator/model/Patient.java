package com.alabelewe.datavalidator.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.util.List;


@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY, generator = "patient_id_gen")
    @SequenceGenerator(name = "patient_id_gen", sequenceName = "patient_id_seq")
    @Column(name="patientId", nullable=false, updatable=false)
    private Long id;

    @Size(max = 100)
    @NotNull
    @Column(name = "first_name", nullable=false, length = 100)
    private String firstName;

    @Size(max = 100)
    @NotNull
    @Column(name="middle_name", nullable=false, length = 100)
    private String middleName;

    @Size(max = 100)
    @NotNull
    @Column(name="last_name", nullable=false, length = 100)
    private String lastName;
    @NotNull
    @Column(name="age")
    private Integer age;
    @Size(max = 100)
    @NotNull
    @Column(name="email", nullable=false, length = 100)
    private String email;
    @Column(name="pre_existing_conditions")
    private List<String> preexistingConditions;
    @Column(name="consent_given")
    private Boolean consentGiven;
    @Column(name="policy_number")
    private Integer policyNumber;
    @Column(name="registration_date")
    private LocalDate registrationDate;
    @Column(name="date_of_birth")
    private LocalDate birthDate;
    @Column(name="blood_type")
    private String bloodType;
    @Column(name="insurer_id")
    private String insurerId;
    private Address address;
    @Column(name="ssn")
    private String ssn;
//    @NotNull
//    @ColumnDefault("now()")
//    @Temporal(TemporalType.TIMESTAMP)
//    @Column(name="created_at")
//    private Instant createdDate;
//    @Column(name="modified_date")
//    private Instant modifiedDate;



}
