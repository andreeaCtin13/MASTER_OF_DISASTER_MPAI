package com.example.masterOfDisaster.dto;


import com.example.masterOfDisaster.entity.Comanda;
import com.example.masterOfDisaster.entity.TipUtilizator;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
public class UtilizatorDTO {
    private Long id;
    private TipUtilizator tipUtilizator;
    private String nume;
    private List<Comanda> comenzi;
}
