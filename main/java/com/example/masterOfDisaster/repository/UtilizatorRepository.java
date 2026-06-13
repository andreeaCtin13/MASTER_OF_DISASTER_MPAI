package com.example.masterOfDisaster.repository;

import com.example.masterOfDisaster.entity.Utilizator;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UtilizatorRepository extends JpaRepository<Utilizator,Long> {
}
