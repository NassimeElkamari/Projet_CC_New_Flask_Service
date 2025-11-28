package com.example.joueur_service.repository;

import com.example.joueur_service.dto.ResponseDtoJoueur;
import com.example.joueur_service.entitie.Joueur;
import feign.Param;
import org.hibernate.annotations.processing.SQL;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JoueurRepository extends JpaRepository<Joueur,Long> {

    @Query("SELECT j FROM Joueur j ORDER BY j.nombreBut DESC")
    List<Joueur> getListJoueursSorted();

    @Query("SELECT SUM(j.nombreBut) FROM Joueur j WHERE j.idEquipe = :equipeId")
    Long getTotalButs(@Param("equipeId") Long equipeId);

    @Query("SELECT SUM(j.salaire) FROM Joueur j WHERE j.idEquipe = :equipeId")
    Long getTotalSalaire(@Param("equipeId") Long equipeId);










}

