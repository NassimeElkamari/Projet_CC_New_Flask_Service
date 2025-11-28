package com.example.joueur_service.service;


import com.example.joueur_service.client.EquipeClient;
import com.example.joueur_service.dto.RequestDtoJoueur;
import com.example.joueur_service.dto.ResponseDtoEquipe;
import com.example.joueur_service.dto.ResponseDtoJoueur;
import com.example.joueur_service.entitie.Joueur;
import com.example.joueur_service.mapper.JoueurMappers;
import com.example.joueur_service.repository.JoueurRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class JoueurService {

    private JoueurRepository joueurRepository;
    private JoueurMappers mappers;
    private EquipeClient equipeClient;


    public JoueurService(JoueurRepository joueurRepository, JoueurMappers mappers ,  EquipeClient equipeClient) {
        this.joueurRepository = joueurRepository;
        this.mappers = mappers;
        this.equipeClient = equipeClient;

    }

    public ResponseDtoJoueur createJoueur(RequestDtoJoueur res){
        Joueur joueur = mappers.DtoToEntity(res);
        ResponseDtoJoueur responseDtoJoueur = mappers.EntityToDto(joueurRepository.save(joueur));
        ResponseDtoEquipe equipe = equipeClient.getEquipeById(responseDtoJoueur.getIdEquipe());
        responseDtoJoueur.setEquipe(equipe);
        return  responseDtoJoueur;
    }

    public List<ResponseDtoJoueur> getAllJoueur(){
        List<Joueur> joueurs = joueurRepository.findAll();
        List<ResponseDtoJoueur> responseDtoJoueurs = new ArrayList<>();
        for (Joueur joueur : joueurs) {
            ResponseDtoEquipe equipe = equipeClient.getEquipeById(joueur.getIdEquipe());
            joueur.setEquipe(equipe);
            responseDtoJoueurs.add(mappers.EntityToDto(joueur));
        }
        return responseDtoJoueurs;
    }

    public ResponseDtoJoueur getJoueurById(Long id){
        Joueur joueur = joueurRepository.findById(id).orElseThrow(()->
                new RuntimeException("Joueur id not found"));
        ResponseDtoEquipe equipe = equipeClient.getEquipeById(joueur.getIdEquipe());
        joueur.setEquipe(equipe);
        return mappers.EntityToDto(joueur);
    }

    public ResponseDtoJoueur updateJoueur(RequestDtoJoueur requestDtoJoueur , Long id){
        Joueur existant = joueurRepository.findById(id).orElseThrow(()->
                new RuntimeException("Joueur id not found"));

        Joueur newJoueur = mappers.DtoToEntity(requestDtoJoueur);

        BeanUtils.copyProperties(newJoueur, existant , "id");

        return mappers.EntityToDto(joueurRepository.save(existant));
    }

    public ResponseDtoJoueur updateButsJoueur(Long buts , Long id){
        Joueur existant = joueurRepository.findById(id).orElseThrow(()->
                new RuntimeException("Joueur id not found"));

        existant.setNombreBut(buts);

        return mappers.EntityToDto(joueurRepository.save(existant));
    }

    public void deleteJoueur(Long id){
        Joueur joueur = joueurRepository.findById(id).orElseThrow(()->
                new RuntimeException("Joueur id not found"));
        joueurRepository.delete(joueur);
        return;
    }

    public List<ResponseDtoJoueur> getListJoueursSorted(){
        List<Joueur> joueurs = joueurRepository.getListJoueursSorted();
        List<ResponseDtoJoueur> responseDtoJoueurs = new ArrayList<>();
        for (Joueur joueur : joueurs) {
            ResponseDtoEquipe equipe = equipeClient.getEquipeById(joueur.getIdEquipe());
            joueur.setEquipe(equipe);
            responseDtoJoueurs.add(mappers.EntityToDto(joueur));
        }
        return responseDtoJoueurs;
    }

    public Long getTotalButsParEquipe(Long equipeId){
        return joueurRepository.getTotalButs(equipeId);
    }

    public Long getTotalSalaireParEquipe(Long equipeId){
        return joueurRepository.getTotalSalaire(equipeId);
    }

}
