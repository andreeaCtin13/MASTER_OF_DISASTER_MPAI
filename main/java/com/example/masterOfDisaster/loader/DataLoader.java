package com.example.masterOfDisaster.loader;

import com.example.masterOfDisaster.dto.UtilizatorDTO;
import com.example.masterOfDisaster.service.UtilizatorService;
import lombok.RequiredArgsConstructor;
import org.osgi.resource.Resource;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {
    private final ObjectMapper objectMapper;
    private final UtilizatorService utilizatorService;

    @Override
    public void run(String... args) throws Exception {
        ClassPathResource resource = new ClassPathResource("data/utilizatori.txt");

        List<UtilizatorDTO> entities = objectMapper.readValue(resource.getInputStream(), new TypeReference<List<UtilizatorDTO>>() {});

        for (UtilizatorDTO dto:entities) {
            utilizatorService.addUtilizator(dto);
        }
    }
}
