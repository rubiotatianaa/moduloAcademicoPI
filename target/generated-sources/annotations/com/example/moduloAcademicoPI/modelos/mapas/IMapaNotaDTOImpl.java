package com.example.moduloAcademicoPI.modelos.mapas;

import com.example.moduloAcademicoPI.modelos.Nota;
import com.example.moduloAcademicoPI.modelos.dtos.NotaDTO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-08T08:45:44-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 24.0.2 (Oracle Corporation)"
)
@Component
public class IMapaNotaDTOImpl implements IMapaNotaDTO {

    @Override
    public NotaDTO convertirADTO(Nota nota) {
        if ( nota == null ) {
            return null;
        }

        NotaDTO notaDTO = new NotaDTO();

        notaDTO.setValor( nota.getValor() );
        notaDTO.setTipoEvaluacion( nota.getTipoEvaluacion() );
        notaDTO.setFecha( nota.getFecha() );

        return notaDTO;
    }

    @Override
    public List<NotaDTO> convertirListaADTO(List<Nota> lista) {
        if ( lista == null ) {
            return null;
        }

        List<NotaDTO> list = new ArrayList<NotaDTO>( lista.size() );
        for ( Nota nota : lista ) {
            list.add( convertirADTO( nota ) );
        }

        return list;
    }
}
