package com.example.moduloAcademicoPI.servicios;

import com.example.moduloAcademicoPI.modelos.Estudiante;
import com.example.moduloAcademicoPI.modelos.dtos.EstudianteDTO;
import com.example.moduloAcademicoPI.modelos.mapas.IMapaEstudianteDTO;
import com.example.moduloAcademicoPI.repositorios.IEstudianteRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.example.moduloAcademicoPI.ayudas.MensajeError.*;

@Service
public class EstudianteServicio {

    @Autowired
    IEstudianteRepositorio repositorio;

    @Autowired
    IMapaEstudianteDTO mapa;

    public EstudianteDTO guardarEstudiante(Estudiante datos)throws Exception{
        try{
            return mapa.convertir_modelo_a_dto(repositorio.save(datos));

        }catch(Exception error){
            throw new Exception(ERROR_GENERAL.getDescripcion()+ error.getMessage());

        }
    }

    public List<EstudianteDTO> buscarTodosLosEstudiantes()throws Exception{
        try{
            return mapa.convertir_lista_a_dto(repositorio.findAll());

        }catch(Exception error){
            throw new Exception(ERROR_ESTUDIANTE_NO_ENCONTRADO.getDescripcion()+ error.getMessage());
        }
    }

}
