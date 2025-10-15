package com.example.moduloAcademicoPI.repositorios;

import com.example.moduloAcademicoPI.modelos.Materia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IMateriaRepositorio extends JpaRepository<Materia, Integer> {

    //buacar materia por nombre exacto
    Optional<Materia> findByNombreMateria(String nombreMateria);

    // buscar materia por codigo
    Optional<Materia>findByCodigoMateria(String codigoMateria);
}
