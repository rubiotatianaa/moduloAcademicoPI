package com.example.moduloAcademicoPI.modelos.mapas;

import com.example.moduloAcademicoPI.modelos.Estudiante;
import com.example.moduloAcademicoPI.modelos.Matricula;
import com.example.moduloAcademicoPI.modelos.dtos.MatriculaDTO;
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
public class IMapaMatriculaDTOImpl implements IMapaMatriculaDTO {

    @Override
    public MatriculaDTO convertirADTO(Matricula matricula) {
        if ( matricula == null ) {
            return null;
        }

        MatriculaDTO matriculaDTO = new MatriculaDTO();

        matriculaDTO.setId( matriculaEstudianteId( matricula ) );
        matriculaDTO.setPeriodo( matricula.getPeriodo() );

        return matriculaDTO;
    }

    @Override
    public List<MatriculaDTO> convertirListaADTO(List<Matricula> lista) {
        if ( lista == null ) {
            return null;
        }

        List<MatriculaDTO> list = new ArrayList<MatriculaDTO>( lista.size() );
        for ( Matricula matricula : lista ) {
            list.add( convertirADTO( matricula ) );
        }

        return list;
    }

    private Integer matriculaEstudianteId(Matricula matricula) {
        if ( matricula == null ) {
            return null;
        }
        Estudiante estudiante = matricula.getEstudiante();
        if ( estudiante == null ) {
            return null;
        }
        Integer id = estudiante.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}
