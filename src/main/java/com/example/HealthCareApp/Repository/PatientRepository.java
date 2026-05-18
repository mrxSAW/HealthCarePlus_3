package com.example.HealthCareApp.Repository;

import com.example.HealthCareApp.Entity.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepository extends JpaRepository<Patient,Integer> {

    Page<Patient> findByNomContainingIgnoreCase(String nom, Pageable pageable);
}
