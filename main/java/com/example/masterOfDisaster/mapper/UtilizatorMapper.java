package com.example.masterOfDisaster.mapper;

import com.example.masterOfDisaster.dto.UtilizatorDTO;
import com.example.masterOfDisaster.entity.Utilizator;
import org.springframework.stereotype.Component;

@Component
public class UtilizatorMapper {
    public UtilizatorDTO toDTO(Utilizator u){
        return new UtilizatorDTO(u.getId(),u.getTipUtilizator(),u.getNume(),u.getComenzi());
    }
    public Utilizator toEntity(UtilizatorDTO u){
        return new Utilizator(u.getId(),u.getTipUtilizator(),u.getNume(),u.getComenzi());
    }
}
