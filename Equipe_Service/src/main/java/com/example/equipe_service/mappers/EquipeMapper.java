package com.example.equipe_service.mappers;

import com.example.equipe_service.dto.RequestDtoEquipe;
import com.example.equipe_service.dto.ResponseDtoEquipe;
import com.example.equipe_service.entities.Equipe;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;


@Component
public class EquipeMapper {

    public ResponseDtoEquipe EntityToDto(Equipe equipe) {
        ResponseDtoEquipe dto = new ResponseDtoEquipe();
        BeanUtils.copyProperties(equipe, dto);
        return dto;
    }

    public Equipe DtoToEntity(RequestDtoEquipe dto) {
        Equipe equipe = new Equipe();
        BeanUtils.copyProperties(dto, equipe);
        return equipe;
    }
}
