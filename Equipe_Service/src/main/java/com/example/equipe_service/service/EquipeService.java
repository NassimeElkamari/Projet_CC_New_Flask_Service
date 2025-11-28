package com.example.equipe_service.service;


import com.example.equipe_service.dto.RequestDtoEquipe;
import com.example.equipe_service.dto.ResponseDtoEquipe;
import com.example.equipe_service.entities.Equipe;
import com.example.equipe_service.mappers.EquipeMapper;
import com.example.equipe_service.repository.EquipeRepository;
import org.apache.catalina.connector.Response;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EquipeService {

    private EquipeRepository equipeRepository;
    private EquipeMapper  mapper;

    public EquipeService(EquipeRepository equipeRepository ,  EquipeMapper mapper) {
        this.equipeRepository = equipeRepository;
        this.mapper = mapper;

    }

    public ResponseDtoEquipe createEquipe(RequestDtoEquipe requestDtoEquipe) {
        Equipe equipe = new Equipe();
        equipe = mapper.DtoToEntity(requestDtoEquipe);
        Equipe saved = equipeRepository.save(equipe);

        return  mapper.EntityToDto(saved);
    }

    public List<ResponseDtoEquipe> getAllEquipes() {
        List<Equipe> equipes = equipeRepository.findAll();
        List<ResponseDtoEquipe> responseDtoEquipes = new ArrayList<>();
        for (Equipe equipe : equipes) {
            responseDtoEquipes.add(mapper.EntityToDto(equipe));
        }
        return responseDtoEquipes;
    }

    public ResponseDtoEquipe getEquipeById(Long id) {
        Equipe equipe = equipeRepository.findById(id).orElseThrow(() ->
                new RuntimeException("Equipe not found"));
        return mapper.EntityToDto(equipe);
    }

    public ResponseDtoEquipe  updateEquipe(RequestDtoEquipe requestDtoEquipe , Long id) {
        Equipe NewEquipe = mapper.DtoToEntity(requestDtoEquipe);
        Equipe existing = equipeRepository.findById(id).orElseThrow(() ->
                new RuntimeException("Equipe not found"));

        BeanUtils.copyProperties(NewEquipe, existing  , "id");

        return mapper.EntityToDto(equipeRepository.save(NewEquipe));

    }

    public void deleteEquipe(Long id) {
        Equipe equipe = equipeRepository.findById(id).orElseThrow(() ->
                new RuntimeException("Equipe not found"));
        equipeRepository.delete(equipe);
        return ;
    }

}
