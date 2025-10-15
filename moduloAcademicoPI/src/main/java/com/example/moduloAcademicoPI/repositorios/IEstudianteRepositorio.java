package com.example.moduloAcademicoPI.repositorios;

import com.example.moduloAcademicoPI.modelos.Estudiante;
import com.example.moduloAcademicoPI.modelos.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IEstudianteRepositorio extends JpaRepository<Estudiante, Integer> {

    //Buscar estudiante por ID
    Optional<Estudiante> findById(Integer id);
}
