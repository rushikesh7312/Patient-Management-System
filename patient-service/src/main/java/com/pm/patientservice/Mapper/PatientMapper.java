package com.pm.patientservice.Mapper;

import com.pm.patientservice.Model.Patient;
import com.pm.patientservice.dto.PatientResponseDTO;

import java.time.LocalDate;

public class PatientMapper {

    public static PatientResponseDTO toDTO(Patient patient) {
       PatientResponseDTO patientDTO = new PatientResponseDTO();
        patientDTO.setId(patient.getId().toString());
        patientDTO.setName(patient.getName());
        patientDTO.setEmail(patient.getEmail());
        patientDTO.setAddress(patient.getAddress());
        patientDTO.setDateOfBirth(patient.getDateOfBirth().toString());
        patientDTO.setRegisteredDate(patient.getRegisteredDate().toString());
        patientDTO.setDischargeDate(patient.getDischargeDate() != null ? patient.getDischargeDate().toString() : null);
        return patientDTO;

    }

    public static Patient tomodel(PatientResponseDTO patientResponseDTO) {
        Patient patient = new Patient();
        patient.setName(patientResponseDTO.getName());
        patient.setEmail(patientResponseDTO.getEmail());
        patient.setAddress(patientResponseDTO.getAddress());
        patient.setDateOfBirth(LocalDate.parse(patientResponseDTO.getDateOfBirth()));
        patient.setRegisteredDate(LocalDate.parse(patientResponseDTO.getRegisteredDate()));
        patient.setDischargeDate(patientResponseDTO.getDischargeDate() != null ? LocalDate.parse(patientResponseDTO.getDischargeDate()) : null);
        return patient;
    }
}
