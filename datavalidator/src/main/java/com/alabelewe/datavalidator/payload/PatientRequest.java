package com.alabelewe.datavalidator.payload;




import com.alabelewe.datavalidator.model.Address;
import com.alabelewe.datavalidator.model.Patient;
import com.alabelewe.datavalidator.validation.validationgroup.OnCreate;
import com.alabelewe.datavalidator.validation.validationgroup.OnUpdate;
import com.alabelewe.datavalidator.validation.validationgroup.ValidAddress;
import jakarta.persistence.Column;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.validator.constraints.UUID;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class PatientRequest {

    @NotBlank
    private String firstName;
    @NotEmpty
    private String middleName;
    @NotNull
    private String lastName;
    @Email(groups = OnCreate.class)
    private String email;
    @Min(value = 15, message = "The age should not be lower than {value}")
    @Max(value = 80, message = "The age should not be higher than {value}")
    private Integer age;

    @Size(min = 0, max = 10, groups = OnUpdate.class)
    private List<String> preexistingConditions;

    @NotNull(groups = OnCreate.class, message = "Consent must be provided")
    @AssertTrue(groups = OnCreate.class , message = "Consent must be given to create a new patient")
    private Boolean consentGiven;
    @PositiveOrZero
    private Integer policyNumber;
    @FutureOrPresent
    private LocalDate registrationDate;
    @Past
    private LocalDate birthDate;
    @Pattern(regexp = "(A|B|AB|0[+-])")
    private String bloodType;

    @UUID(groups = OnCreate.class)
    private String insurerId;

    @Valid
    @ValidAddress(value = StateFormat.ANSI, groups = OnCreate.class)
    private Address address;

    @NotBlank
    @Pattern(regexp = "[0-9]{3}-[0-9]{2}-[0-9]{4}")
    private String ssn;



    public Patient toEntity() {
        return  Patient.builder()
                .firstName(firstName)
                .middleName(middleName)
                .lastName(lastName)
                .email(email)
                .age(age)
                .preexistingConditions(preexistingConditions)
                .consentGiven(consentGiven)
                .policyNumber(policyNumber)
                .registrationDate(registrationDate)
                .birthDate(birthDate)
                .bloodType(bloodType)
                .insurerId(insurerId)
                .address(address)
                .ssn(ssn)
                .build();
    }

}
