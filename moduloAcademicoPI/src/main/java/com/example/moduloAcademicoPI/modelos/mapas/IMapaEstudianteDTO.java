package com.example.moduloAcademicoPI.modelos.mapas;

import com.example.moduloAcademicoPI.modelos.Estudiante;
import com.example.moduloAcademicoPI.modelos.dtos.EstudianteDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IMapaEstudianteDTO {

    IMapaEstudianteDTO INSTANCE= Mappers.getMapper(IMapaEstudianteDTO.class);

    @Mapping(source="usuario.nombre", target="nombre")
    @Mapping(source="usuario.contrasena", target="contrasena")
    @Mapping(source="usuario.rol", target="rol")
    @Mapping(source="promedio", target="promedio")
    @Mapping(source="fechaNacimiento", target="fechaNacimiento")
    EstudianteDTO convertir_modelo_a_dto(Estudiante estudiante);


    List<EstudianteDTO> convertir_lista_a_dto(List<Estudiante>lista);
}
