package com.example.moduloAcademicoPI.repositorios;

import com.example.moduloAcademicoPI.ayudas.TipoEvaluacion;
import com.example.moduloAcademicoPI.modelos.Nota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface INotaRepositorio extends JpaRepository<Nota, Integer> {

    //Buscando por valor en especifico
    Optional<Nota> findByValor(double valor);

    //Buscando por tipo de evaluación
    Optional<Nota> findByTipoEvaluacion(TipoEvaluacion tipoEvaluacion);
}
