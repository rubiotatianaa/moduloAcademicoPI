package com.example.moduloAcademicoPI.repositorios;

import com.example.moduloAcademicoPI.modelos.Matricula;
import jakarta.persistence.Entity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IMatriculaRepositorio extends JpaRepository<Matricula, Integer> {

    // Buscar matrícula por periodo exacto
    List<Matricula> findByPeriodo(String periodo);
}
