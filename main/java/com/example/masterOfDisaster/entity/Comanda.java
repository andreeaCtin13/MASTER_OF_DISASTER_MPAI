package com.example.masterOfDisaster.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "comenzi")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString(exclude = "chelner")
public class Comanda {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private TipComanda tipComanda;

    private String preparate;

    @ManyToOne
    @JoinColumn(name = "chelner_id")
    private Utilizator chelner;
}
