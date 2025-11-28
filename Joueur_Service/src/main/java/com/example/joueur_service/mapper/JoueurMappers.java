package com.example.joueur_service.mapper;


import com.example.joueur_service.dto.RequestDtoJoueur;
import com.example.joueur_service.dto.ResponseDtoJoueur;
import com.example.joueur_service.entitie.Joueur;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class JoueurMappers {

    public ResponseDtoJoueur EntityToDto(Joueur joueur){
        ResponseDtoJoueur responseDtoJoueur = new ResponseDtoJoueur();
        BeanUtils.copyProperties(joueur,  responseDtoJoueur);
        return responseDtoJoueur;
    }

    public Joueur  DtoToEntity(RequestDtoJoueur requestDtoJoueur){
        Joueur joueur = new Joueur();
        BeanUtils.copyProperties(requestDtoJoueur, joueur);
        return joueur;
    }
}
