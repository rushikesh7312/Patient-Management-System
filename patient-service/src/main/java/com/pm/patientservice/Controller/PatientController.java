package com.pm.patientservice.Controller;

import com.pm.patientservice.Service.PatientService;
import com.pm.patientservice.dto.PatientResponseDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping
    public ResponseEntity<List<PatientResponseDTO>> getAllPatients() {
        List<PatientResponseDTO> patients = patientService.getPatients();
        return ResponseEntity.ok(patients);
    }

    @PostMapping
    public ResponseEntity<PatientResponseDTO> createPatient(@Valid @RequestBody PatientResponseDTO patientResponseDTO) {
        PatientResponseDTO createdPatient = patientService.createPatient(patientResponseDTO);
        return ResponseEntity.ok().body(createdPatient);

    }
}
