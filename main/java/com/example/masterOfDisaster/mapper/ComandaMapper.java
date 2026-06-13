package com.example.masterOfDisaster.mapper;

import com.example.masterOfDisaster.dto.ComandaDTO;
import com.example.masterOfDisaster.entity.Comanda;
import com.example.masterOfDisaster.entity.Utilizator;
import com.example.masterOfDisaster.service.ComandaService;
import com.example.masterOfDisaster.service.UtilizatorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ComandaMapper {
    private final UtilizatorService utilizatorService;
    private final UtilizatorMapper utilizatorMapper;

    public ComandaDTO toDTO(Comanda c){
        return new ComandaDTO(c.getId(),c.getTipComanda(),c.getPreparate(),c.getChelner().getId());
    }

    public Comanda toEntity(ComandaDTO c){
        Utilizator chelner = utilizatorMapper.toEntity(utilizatorService.getUtilizatorById(c.getChelner_id()));
        return new Comanda(c.getId(),c.getTipComanda(),c.getPreparate(),chelner);
    }

}
