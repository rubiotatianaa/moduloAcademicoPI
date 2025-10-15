package com.example.moduloAcademicoPI.modelos.mapas;

import com.example.moduloAcademicoPI.modelos.Materia;
import com.example.moduloAcademicoPI.modelos.dtos.MateriaDTO;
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
public class IMapaMateriaDTOImpl implements IMapaMateriaDTO {

    @Override
    public MateriaDTO convertir_a_dto(Materia materia) {
        if ( materia == null ) {
            return null;
        }

        MateriaDTO materiaDTO = new MateriaDTO();

        materiaDTO.setNombreMateria( materia.getNombreMateria() );
        materiaDTO.setCodigoMateria( materia.getCodigoMateria() );

        return materiaDTO;
    }

    @Override
    public List<MateriaDTO> convertir_a_dto(List<Materia> lista) {
        if ( lista == null ) {
            return null;
        }

        List<MateriaDTO> list = new ArrayList<MateriaDTO>( lista.size() );
        for ( Materia materia : lista ) {
            list.add( convertir_a_dto( materia ) );
        }

        return list;
    }
}
