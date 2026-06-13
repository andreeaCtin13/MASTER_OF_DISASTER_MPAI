package com.example.masterOfDisaster.service;

import com.example.masterOfDisaster.dto.ComandaDTO;
import com.example.masterOfDisaster.dto.UtilizatorDTO;
import com.example.masterOfDisaster.mapper.ComandaMapper;
import com.example.masterOfDisaster.mapper.UtilizatorMapper;
import com.example.masterOfDisaster.repository.UtilizatorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UtilizatorService {

    private final UtilizatorRepository repository;
    private final UtilizatorMapper mapper;

    public UtilizatorDTO getUtilizatorById(Long id){
        return mapper.toDTO(repository.getReferenceById(id));
    }

    public void addUtilizator(UtilizatorDTO dto){
        repository.save(mapper.toEntity(dto));
    }

    public List<UtilizatorDTO> getAll(){
        return repository.findAll().stream().map(x->mapper.toDTO(x)).toList();
    }
}
