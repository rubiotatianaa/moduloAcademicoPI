package com.example.moduloAcademicoPI.modelos.mapas;

import com.example.moduloAcademicoPI.modelos.Materia;
import com.example.moduloAcademicoPI.modelos.dtos.MateriaDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IMapaMateriaDTO {

    IMapaMateriaDTO INSTANCE = Mappers.getMapper(IMapaMateriaDTO.class);

    @Mapping(source = "nombreMateria", target = "nombreMateria")
    @Mapping(source = "codigoMateria", target = "codigoMateria")
    MateriaDTO convertir_a_dto(Materia materia);

    List<MateriaDTO> convertir_a_dto(List<Materia> lista);
}
