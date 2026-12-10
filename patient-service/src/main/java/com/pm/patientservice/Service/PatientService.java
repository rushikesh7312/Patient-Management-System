package com.pm.patientservice.Service;

import com.pm.patientservice.Mapper.PatientMapper;
import com.pm.patientservice.Model.Patient;
import com.pm.patientservice.Repositary.PatientRepositary;
import com.pm.patientservice.dto.PatientResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {
    @Autowired
    private PatientRepositary patientRepositary;

    public PatientService(PatientRepositary patientRepositary) {
        this.patientRepositary = patientRepositary;
    }

    public List<PatientResponseDTO> getPatients() {

        List<Patient> patients = patientRepositary.findAll();

        List<PatientResponseDTO> patientRepositaryDTOs = patients.stream()
                .map(PatientMapper::toDTO).toList();

        return patientRepositaryDTOs;

    }

    public PatientResponseDTO createPatient(PatientResponseDTO patientResponseDTO)
    {
        Patient newPatient = patientRepositary.save(PatientMapper.tomodel(patientResponseDTO));
        return PatientMapper.toDTO(newPatient);


    }
}
