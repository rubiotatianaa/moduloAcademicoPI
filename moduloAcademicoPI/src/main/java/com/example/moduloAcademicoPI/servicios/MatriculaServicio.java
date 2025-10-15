package com.example.moduloAcademicoPI.servicios;

import com.example.moduloAcademicoPI.ayudas.MensajeError;
import com.example.moduloAcademicoPI.modelos.Matricula;
import com.example.moduloAcademicoPI.modelos.dtos.MatriculaDTO;
import com.example.moduloAcademicoPI.modelos.mapas.IMapaMatriculaDTO;
import com.example.moduloAcademicoPI.repositorios.IMatriculaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import static com.example.moduloAcademicoPI.ayudas.MensajeError.ERROR_MATRICULA_NO_ENCONTRADA;
import static com.example.moduloAcademicoPI.ayudas.MensajeError.ERROR_NO_ENCONTRADO;

@Service
public class MatriculaServicio {

    @Autowired
    IMatriculaRepositorio repositorio;

    @Autowired
    IMapaMatriculaDTO mapa;

    // Guardar una matrícula
    public MatriculaDTO guardarMatricula(Matricula datosMatricula) throws Exception {
        try {
            return mapa.convertirADTO(repositorio.save(datosMatricula));
        } catch (Exception error) {
            throw new Exception(ERROR_NO_ENCONTRADO.getDescripcion()+ error.getMessage());
        }
    }

    // Buscar todas las matrículas
    public List<MatriculaDTO> buscarTodasLasMatriculas() throws Exception {
        try {
            return mapa.convertirListaADTO(repositorio.findAll());
        } catch (Exception error) {
            throw new Exception(ERROR_MATRICULA_NO_ENCONTRADA.getDescripcion()+ error.getMessage());
        }
    }

    // Buscar matrícula por ID
    public MatriculaDTO buscarMatriculaPorId(Integer id) throws Exception {
        try {
            Optional<Matricula> matriculaBuscada = repositorio.findById(id);
            if (matriculaBuscada.isPresent()) {
                return mapa.convertirADTO(matriculaBuscada.get());
            } else {
                throw new Exception("Matrícula con ID " + id + " no encontrada.");
            }
        } catch (Exception error) {
            throw new Exception(MensajeError. ERROR_NO_ENCONTRADO.getDescripcion()+ error.getMessage());
        }
    }

    // Buscar matrículas por periodo
    public List<MatriculaDTO> buscarMatriculasPorPeriodo(String periodo) throws Exception {
        try {
            return mapa.convertirListaADTO(repositorio.findByPeriodo(periodo));
        } catch (Exception error) {
            throw new Exception(MensajeError.ERROR_MATRICULA_NO_ENCONTRADA.getDescripcion()+ error.getMessage());
        }
    }

}
