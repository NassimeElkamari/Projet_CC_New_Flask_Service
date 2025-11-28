package com.example.joueur_service.entitie;

import com.example.joueur_service.dto.ResponseDtoEquipe;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class Joueur {

    @Id @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String position;
    private Long salaire;
    private Long nombreBut;
    private Long idEquipe;

    @Transient
    private ResponseDtoEquipe equipe;



}
