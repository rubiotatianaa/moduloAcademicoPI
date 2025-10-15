package com.example.moduloAcademicoPI.modelos.mapas;

import com.example.moduloAcademicoPI.ayudas.RolesUsuario;
import com.example.moduloAcademicoPI.modelos.Estudiante;
import com.example.moduloAcademicoPI.modelos.Usuario;
import com.example.moduloAcademicoPI.modelos.dtos.EstudianteDTO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-08T08:45:45-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 24.0.2 (Oracle Corporation)"
)
@Component
public class IMapaEstudianteDTOImpl implements IMapaEstudianteDTO {

    @Override
    public EstudianteDTO convertir_modelo_a_dto(Estudiante estudiante) {
        if ( estudiante == null ) {
            return null;
        }

        EstudianteDTO estudianteDTO = new EstudianteDTO();

        estudianteDTO.setNombre( estudianteUsuarioNombre( estudiante ) );
        estudianteDTO.setContrasena( estudianteUsuarioContrasena( estudiante ) );
        estudianteDTO.setRol( estudianteUsuarioRol( estudiante ) );
        estudianteDTO.setPromedio( estudiante.getPromedio() );
        estudianteDTO.setFechaNacimiento( estudiante.getFechaNacimiento() );

        return estudianteDTO;
    }

    @Override
    public List<EstudianteDTO> convertir_lista_a_dto(List<Estudiante> lista) {
        if ( lista == null ) {
            return null;
        }

        List<EstudianteDTO> list = new ArrayList<EstudianteDTO>( lista.size() );
        for ( Estudiante estudiante : lista ) {
            list.add( convertir_modelo_a_dto( estudiante ) );
        }

        return list;
    }

    private String estudianteUsuarioNombre(Estudiante estudiante) {
        if ( estudiante == null ) {
            return null;
        }
        Usuario usuario = estudiante.getUsuario();
        if ( usuario == null ) {
            return null;
        }
        String nombre = usuario.getNombre();
        if ( nombre == null ) {
            return null;
        }
        return nombre;
    }

    private String estudianteUsuarioContrasena(Estudiante estudiante) {
        if ( estudiante == null ) {
            return null;
        }
        Usuario usuario = estudiante.getUsuario();
        if ( usuario == null ) {
            return null;
        }
        String contrasena = usuario.getContrasena();
        if ( contrasena == null ) {
            return null;
        }
        return contrasena;
    }

    private RolesUsuario estudianteUsuarioRol(Estudiante estudiante) {
        if ( estudiante == null ) {
            return null;
        }
        Usuario usuario = estudiante.getUsuario();
        if ( usuario == null ) {
            return null;
        }
        RolesUsuario rol = usuario.getRol();
        if ( rol == null ) {
            return null;
        }
        return rol;
    }
}
