package com.pm.patientservice.Repositary;

import com.pm.patientservice.Model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PatientRepositary extends JpaRepository<Patient, UUID> {

}
