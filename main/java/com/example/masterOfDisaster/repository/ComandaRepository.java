package com.example.masterOfDisaster.repository;

import com.example.masterOfDisaster.entity.Comanda;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComandaRepository extends JpaRepository<Comanda,Long> {
}
