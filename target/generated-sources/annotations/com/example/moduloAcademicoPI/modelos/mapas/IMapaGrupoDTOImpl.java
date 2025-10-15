package com.example.moduloAcademicoPI.modelos.mapas;

import com.example.moduloAcademicoPI.modelos.Grupo;
import com.example.moduloAcademicoPI.modelos.dtos.GrupoDTO;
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
public class IMapaGrupoDTOImpl implements IMapaGrupoDTO {

    @Override
    public GrupoDTO convertirADTO(Grupo grupo) {
        if ( grupo == null ) {
            return null;
        }

        GrupoDTO grupoDTO = new GrupoDTO();

        grupoDTO.setNombreGrupo( grupo.getNombreGrupo() );
        grupoDTO.setSemestre( grupo.getSemestre() );

        return grupoDTO;
    }

    @Override
    public List<GrupoDTO> convertirListaADTO(List<Grupo> lista) {
        if ( lista == null ) {
            return null;
        }

        List<GrupoDTO> list = new ArrayList<GrupoDTO>( lista.size() );
        for ( Grupo grupo : lista ) {
            list.add( convertirADTO( grupo ) );
        }

        return list;
    }
}
