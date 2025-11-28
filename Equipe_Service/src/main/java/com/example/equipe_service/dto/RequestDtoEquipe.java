package com.example.equipe_service.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter @AllArgsConstructor @NoArgsConstructor
public class RequestDtoEquipe {

    private String numeroDeSerie;

    private String code;

    private String libelle;
}
