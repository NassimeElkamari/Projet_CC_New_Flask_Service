package com.example.joueur_service.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RequestDtoJoueur {

    private String nom;
    private String position;
    private Long salaire;
    private Long nombreBut;
    private Long idEquipe;
}
