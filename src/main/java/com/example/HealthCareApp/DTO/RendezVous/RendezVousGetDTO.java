package com.example.HealthCareApp.DTO.RendezVous;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class RendezVousGetDTO {

    private int id;

    private LocalDateTime dateRendezVous;
    private String statut;

    private String patientNom;
    private String patientPrenom;
    private String medcinNom;


}
