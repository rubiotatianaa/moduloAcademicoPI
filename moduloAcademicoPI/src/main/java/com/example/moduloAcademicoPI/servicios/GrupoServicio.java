package com.example.moduloAcademicoPI.servicios;

import com.example.moduloAcademicoPI.ayudas.MensajeError;
import com.example.moduloAcademicoPI.modelos.Grupo;
import com.example.moduloAcademicoPI.modelos.dtos.GrupoDTO;
import com.example.moduloAcademicoPI.modelos.mapas.IMapaGrupoDTO;
import com.example.moduloAcademicoPI.repositorios.IGrupoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GrupoServicio {

    @Autowired
    IGrupoRepositorio repositorio;

    @Autowired
    IMapaGrupoDTO mapa;

    // ✅ Crear grupo
    public GrupoDTO guardarGrupo(Grupo datosGrupo) throws Exception {
        try {
            return mapa.convertirADTO(repositorio.save(datosGrupo));
        } catch (Exception error) {
                throw new Exception(MensajeError.ERROR_NO_ENCONTRADO.getDescripcion() + error.getMessage());
        }
    }

    // ✅ Buscar por ID
    public GrupoDTO buscarGrupoPorId(Integer id) throws Exception {
        try {
            Optional<Grupo> grupo = repositorio.findById(id);
            if (grupo.isPresent()) {
                return mapa.convertirADTO(grupo.get());
            } else {
                throw new Exception(MensajeError.ERROR_GRUPO_NO_ENCONTRADO.getDescripcion());
            }
        } catch (Exception error) {
            throw new Exception(MensajeError.ERROR_NO_ENCONTRADO.getDescripcion() + error.getMessage());
        }
    }

    // ✅ Listar todos los grupos
    public List<GrupoDTO> listarGrupos() throws Exception {
        try {
            return mapa.convertirListaADTO(repositorio.findAll());
        } catch (Exception error) {
            throw new Exception(MensajeError.ERROR_NO_ENCONTRADO.getDescripcion() + error.getMessage());
        }
    }

    // ✅ Eliminar grupo
    public void eliminarGrupo(Integer id) throws Exception {
        try {
            Optional<Grupo> grupo = repositorio.findById(id);
            if (grupo.isPresent()) {
                repositorio.deleteById(id);
            } else {
                throw new Exception(MensajeError.ERROR_GRUPO_NO_ENCONTRADO.getDescripcion());
            }
        } catch (Exception error) {
            throw new Exception(MensajeError.ERROR_NO_ENCONTRADO.getDescripcion() + error.getMessage());
        }
    }

    // ✅ Actualizar grupo
    public GrupoDTO actualizarGrupo(Integer id, Grupo datosActualizados) throws Exception {
        try {
            Optional<Grupo> grupoExistente = repositorio.findById(id);
            if (grupoExistente.isPresent()) {
                Grupo grupo = grupoExistente.get();

                // Actualizar los campos necesarios
                grupo.setNombreGrupo(datosActualizados.getNombreGrupo());
                grupo.setSemestre(datosActualizados.getSemestre());

                // Guardar cambios y devolver como DTO
                return mapa.convertirADTO(repositorio.save(grupo));
            } else {
                throw new Exception(MensajeError.ERROR_GRUPO_NO_ENCONTRADO.getDescripcion());
            }
        } catch (Exception error) {
            throw new Exception(MensajeError.ERROR_NO_ENCONTRADO.getDescripcion() + error.getMessage());
        }
    }
}
