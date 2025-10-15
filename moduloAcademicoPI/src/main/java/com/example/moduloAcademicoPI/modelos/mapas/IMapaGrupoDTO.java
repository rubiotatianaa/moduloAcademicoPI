package com.example.moduloAcademicoPI.modelos.mapas;

import com.example.moduloAcademicoPI.modelos.Grupo;
import com.example.moduloAcademicoPI.modelos.dtos.GrupoDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IMapaGrupoDTO {

    IMapaGrupoDTO INSTANCE = Mappers.getMapper(IMapaGrupoDTO.class);

    @Mapping(source = "nombreGrupo", target = "nombreGrupo")
    @Mapping(source = "semestre", target = "semestre")
    GrupoDTO convertirADTO(Grupo grupo);

    List<GrupoDTO> convertirListaADTO(List<Grupo> lista);
}
