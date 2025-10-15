package com.example.moduloAcademicoPI.modelos.mapas;

import com.example.moduloAcademicoPI.modelos.Nota;
import com.example.moduloAcademicoPI.modelos.dtos.NotaDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IMapaNotaDTO {

    @Mapping(source = "valor", target = "valor")
    @Mapping(source = "tipoEvaluacion", target = "tipoEvaluacion")
    @Mapping(source = "fecha", target = "fecha")
    NotaDTO convertirADTO(Nota nota);

    List<NotaDTO> convertirListaADTO(List<Nota> lista);
}
