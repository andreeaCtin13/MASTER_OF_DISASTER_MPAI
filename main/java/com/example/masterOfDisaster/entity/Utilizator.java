package com.example.masterOfDisaster.entity;


import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "utilizatori")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
public class Utilizator {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private TipUtilizator tipUtilizator;

    private String nume;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "chelner_id")
    private List<Comanda> comenzi;
}
