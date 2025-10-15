package com.example.moduloAcademicoPI.servicios;

import com.example.moduloAcademicoPI.modelos.Nota;
import com.example.moduloAcademicoPI.modelos.dtos.NotaDTO;
import com.example.moduloAcademicoPI.modelos.mapas.IMapaNotaDTO;
import com.example.moduloAcademicoPI.repositorios.INotaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.example.moduloAcademicoPI.ayudas.MensajeError.ERROR_NOTA_NO_ENCONTRADA;
import static com.example.moduloAcademicoPI.ayudas.MensajeError.ERROR_NO_ENCONTRADO;

@Service
public class NotaServicio {

    @Autowired
    INotaRepositorio repositorio;

    @Autowired
    IMapaNotaDTO mapa;

    //Funcion guardar
    public NotaDTO guardarNota(Nota notasEstudiante)throws Exception{
        try {

            return mapa.convertirADTO(repositorio.save(notasEstudiante));
        }catch(Exception error){
            throw new Exception(ERROR_NO_ENCONTRADO.getDescripcion() + error.getMessage());
        }
    }

    public List<NotaDTO> buscarTodasLasNotas() throws Exception {
        try {
            // Llama al repositorio para traer todas las notas de la base de datos
            return mapa.convertirListaADTO(repositorio.findAll());
        } catch (Exception error) {
            throw new Exception(ERROR_NOTA_NO_ENCONTRADA.getDescripcion() + error.getMessage());
        }
    }
}
