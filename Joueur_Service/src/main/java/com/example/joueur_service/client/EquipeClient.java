package com.example.joueur_service.client;


import com.example.joueur_service.dto.ResponseDtoEquipe;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "EQUIPESERVICE")
public interface EquipeClient {

    @GetMapping("/v1/equipes/{id}")
    ResponseDtoEquipe getEquipeById(@PathVariable("id") Long id);
}


