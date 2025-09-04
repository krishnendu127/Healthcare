package com.Healthcare.Patient.Entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class AllergyEntity {
    @Id
    private String allergyID;
    private String patiendID;
    private String substance;
    private String reaction;
    private String severity;
    private String recordedDate;
    private String status;
    private String criticality;
    private String notes;
}
