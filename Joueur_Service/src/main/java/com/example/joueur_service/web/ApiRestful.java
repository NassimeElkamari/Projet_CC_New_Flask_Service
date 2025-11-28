package com.example.joueur_service.web;


import com.example.joueur_service.dto.RequestDtoJoueur;
import com.example.joueur_service.dto.ResponseDtoJoueur;
import com.example.joueur_service.entitie.Joueur;
import com.example.joueur_service.service.JoueurService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/joueurs")
public class ApiRestful {

    private JoueurService joueurService;


    public ApiRestful(JoueurService joueurService) {
        this.joueurService = joueurService;
    }

    @PostMapping
    public ResponseEntity<ResponseDtoJoueur> create(@RequestBody RequestDtoJoueur requestDtoJoueur){
        return ResponseEntity.ok(joueurService.createJoueur(requestDtoJoueur));
    }

    @GetMapping
    public ResponseEntity<List<ResponseDtoJoueur>> getAllJoueur(){
        return ResponseEntity.ok(joueurService.getAllJoueur());
    }



    @GetMapping("/{id}")
    public ResponseEntity<ResponseDtoJoueur> getJoueurById(@PathVariable Long id){
        return ResponseEntity.ok(joueurService.getJoueurById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseDtoJoueur> updateJoueur(@RequestBody RequestDtoJoueur requestDtoJoueur , @PathVariable Long id ){
        return ResponseEntity.ok(joueurService.updateJoueur(requestDtoJoueur, id));
    }

    @PutMapping("/{id}/buts/{buts}")
    public ResponseEntity<ResponseDtoJoueur> updateButsJoueur(@PathVariable Long id , @PathVariable Long buts ){
        return ResponseEntity.ok(joueurService.updateButsJoueur(buts, id));
    }

    @DeleteMapping("/{id}")
    public void deleteJoueur(@PathVariable Long id){
        joueurService.deleteJoueur(id);
    }

    @GetMapping("/sorted")
    public ResponseEntity<List<ResponseDtoJoueur>> getAllJoueurSorted(){
        return ResponseEntity.ok(joueurService.getListJoueursSorted());
    }

    @GetMapping("/{id}/totalButs")
    public ResponseEntity<Long> getTotalButs(@PathVariable Long id){
        return ResponseEntity.ok(joueurService.getTotalButsParEquipe(id));
    }

    @GetMapping("/{id}/totalSalaire")
    public ResponseEntity<Long> getTotalSalaire(@PathVariable Long id){
        return ResponseEntity.ok(joueurService.getTotalSalaireParEquipe(id));
    }

}
