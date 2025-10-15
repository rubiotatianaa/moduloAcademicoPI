package com.example.moduloAcademicoPI.modelos.mapas;

import com.example.moduloAcademicoPI.modelos.Matricula;
import com.example.moduloAcademicoPI.modelos.dtos.MatriculaDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IMapaMatriculaDTO {

    IMapaMatriculaDTO INSTANCE = Mappers.getMapper(IMapaMatriculaDTO.class);

    @Mapping(source = "estudiante.id", target = "id")
    @Mapping(source = "periodo", target = "periodo")
    //@Mapping(source = "materia.promedio", target = "promedio")
    MatriculaDTO
    convertirADTO(Matricula matricula);

    List<MatriculaDTO> convertirListaADTO(List<Matricula> lista);
}
