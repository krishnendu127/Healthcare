package com.Healthcare.Patient.Entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDate;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Document(collection = "patients")
public class PatientEntity {
    @Id
    private String patientID;
    private String medicalRecordNumber;
    private String firstName;
    private String lastName;
    private LocalDate birthDate;
    private String gender;
    private String address;
    private List<String> contacts;
    private List<String> insurances;
    private List<AllergyEntity> allergies;
    private LocalDate createdAt;
    private LocalDate updatedAt;
}
