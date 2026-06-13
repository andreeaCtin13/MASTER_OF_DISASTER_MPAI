package com.example.masterOfDisaster.dto;

import com.example.masterOfDisaster.entity.TipComanda;
import com.example.masterOfDisaster.entity.Utilizator;
import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
public class ComandaDTO {
    private Long id;
    private TipComanda tipComanda;
    private String preparate;
    private Long chelner_id;
}
