package com.example.moduloAcademicoPI.repositorios;

import com.example.moduloAcademicoPI.modelos.Grupo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IGrupoRepositorio extends JpaRepository<Grupo, Integer> {

    // Buscar por nombre
    Optional<Grupo> findByNombreGrupo(String nombreGrupo);

    // Buscar por semestre
    Optional<Grupo> findBySemestre(Integer semestre);
}
