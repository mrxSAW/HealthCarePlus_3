package com.example.HealthCareApp.Service;

import com.example.HealthCareApp.DTO.Patient.PatientGetDTO;
import com.example.HealthCareApp.DTO.Patient.PatientPostDTO;
import com.example.HealthCareApp.DTO.Patient.PatientUpdateDTO;
import com.example.HealthCareApp.Entity.Patient;
import com.example.HealthCareApp.Entity.Role;
import com.example.HealthCareApp.Entity.User;
import com.example.HealthCareApp.Mapper.PatientMapper;
import com.example.HealthCareApp.Repository.PatientRepository;
import com.example.HealthCareApp.Repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class PatientService {

    private final PatientRepository repo;
    private final UserRepository userRepository;
    private final PatientMapper mapper;

    public PatientService(PatientRepository repo,UserRepository userRepository ,PatientMapper mapper) {
        this.repo = repo;
        this.userRepository=userRepository;
        this.mapper = mapper;
    }

    public PatientGetDTO save(PatientPostDTO dto) {
        Patient patient = mapper.toEntity(dto);
        if(dto.getUserId()!=null){
            User user=userRepository.findById(dto.getUserId()).orElseThrow(()->new RuntimeException("user introvable"));

            if(user.getRole() != Role.PATIENT) {
                throw new RuntimeException("ce user n'est pas un patient");
            }
          patient.setUser(user);
        }



        Patient savedPatient = repo.save(patient);
        return mapper.toGetDTO(savedPatient);
    }


    public PatientGetDTO getMyProfile(String email) {
        Patient patient = repo.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Patient introuvable pour cet utilisateur"));

        return mapper.toGetDTO(patient);
    }

    public Page<PatientGetDTO> getAll(Pageable pageable) {
        return repo.findAll(pageable).map(patient -> mapper.toGetDTO(patient));
    }

    public Page<PatientGetDTO> searchByNom(String nom, Pageable pageable) {
        return repo.findByNomContainingIgnoreCase(nom, pageable).map(patient -> mapper.toGetDTO(patient));
    }



    public PatientGetDTO getById(int id) {
        Patient patient = repo.findById(id).orElse(null);

        if (patient == null) {
            return null;
        }

        return mapper.toGetDTO(patient);
    }

    public PatientGetDTO update(int id, PatientUpdateDTO dto) {
        Patient patient = repo.findById(id).orElse(null);

        if (patient == null) {
            return null;
        }

        mapper.updatePatientFromDTO(dto, patient);

        Patient updatedPatient = repo.save(patient);
        return mapper.toGetDTO(updatedPatient);
    }

    public void delete(int id) {
        repo.deleteById(id);
    }
}
