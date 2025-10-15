package com.example.moduloAcademicoPI.servicios;

import com.example.moduloAcademicoPI.ayudas.MensajeError;
import com.example.moduloAcademicoPI.modelos.Materia;
import com.example.moduloAcademicoPI.modelos.dtos.MateriaDTO;
import com.example.moduloAcademicoPI.modelos.mapas.IMapaMateriaDTO;
import com.example.moduloAcademicoPI.repositorios.IMateriaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MateriaServicio {

    @Autowired
    IMateriaRepositorio repositorio;

    @Autowired
    IMapaMateriaDTO mapa;

    //guardar materia

    public MateriaDTO guardarMateria(Materia datosMateria)  throws Exception{
        try{
            return mapa.convertir_a_dto(repositorio.save(datosMateria));

        }catch (Exception error) {

            throw new Exception(MensajeError.ERROR_NO_ENCONTRADO.getDescripcion() + error.getMessage());

        }
    }

    //BUSCAR POR CODIGO
    public List<MateriaDTO> buscarTodasLasMaterias() throws Exception {
        try {
            List<Materia> materias = this.repositorio.findAll();
            if (materias.isEmpty()) {
                throw new Exception(MensajeError.ERROR_MATERIA_NO_ENCONTRADA.getDescripcion());
            }
            return mapa.convertir_a_dto(materias);
        } catch (Exception error) {
            throw new Exception(MensajeError.ERROR_NO_ENCONTRADO.getDescripcion() + " " + error.getMessage());
        }
    }

}

