package com.example.equipe_service.web;


import com.example.equipe_service.dto.RequestDtoEquipe;
import com.example.equipe_service.dto.ResponseDtoEquipe;
import com.example.equipe_service.entities.Equipe;
import com.example.equipe_service.service.EquipeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/equipes")
public class ApiRestful {

    private EquipeService equipeService;
    public ApiRestful(EquipeService equipeService) {
        this.equipeService = equipeService;
    }

    @PostMapping
    public ResponseEntity<ResponseDtoEquipe> addEquipe(@RequestBody RequestDtoEquipe equipe) {
        return ResponseEntity.ok(equipeService.createEquipe(equipe));
    }

    @GetMapping
    public ResponseEntity<List<ResponseDtoEquipe>>getEquipe() {
        return ResponseEntity.ok(equipeService.getAllEquipes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseDtoEquipe>getEquipeById(@PathVariable Long id) {
        return ResponseEntity.ok(equipeService.getEquipeById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseDtoEquipe> updateEquipe(@RequestBody RequestDtoEquipe equipe , @PathVariable Long id) {
        return ResponseEntity.ok(equipeService.updateEquipe(equipe, id));
    }

    @DeleteMapping("/{id}")
    public void deleteEquipe(@PathVariable Long id) {
        equipeService.deleteEquipe(id);
    }


}
