package com.example.masterOfDisaster.service;

import com.example.masterOfDisaster.dto.ComandaDTO;
import com.example.masterOfDisaster.dto.UtilizatorDTO;
import com.example.masterOfDisaster.entity.Comanda;
import com.example.masterOfDisaster.entity.TipComanda;
import com.example.masterOfDisaster.entity.Utilizator;
import com.example.masterOfDisaster.mapper.ComandaMapper;
import com.example.masterOfDisaster.repository.ComandaRepository;
import com.example.masterOfDisaster.repository.UtilizatorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ComandaService {
    private final ComandaRepository repository;
    private final ComandaMapper mapper;
    private final UtilizatorRepository utilizatorRepository;

    public ComandaDTO getComandaById(Long id){
        return mapper.toDTO(repository.getReferenceById(id));
    }
    public void addComanda(ComandaDTO dto){
        repository.save(mapper.toEntity(dto));
    }

    public List<ComandaDTO> getComandaForChelner(Long id){
        Utilizator utilizator = utilizatorRepository.findById(id).orElse(null);

        if (utilizator == null) {
            return List.of();
        }

        return utilizator.getComenzi()
                .stream()
                .map(x->mapper.toDTO(x))
                .toList();
    }

    public void deleteComanda(Long id) {
        repository.deleteById(id);
    }

    public void actualizeazaTipComanda(Long idComanda, TipComanda tipComanda) {
        Comanda comanda = repository.findById(idComanda).orElse(null);

        if (comanda == null) {
            return;
        }

        comanda.setTipComanda(tipComanda);
        repository.save(comanda);
    }
}
