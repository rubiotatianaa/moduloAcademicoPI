package com.example.moduloAcademicoPI.modelos.mapas;

import com.example.moduloAcademicoPI.modelos.Usuario;
import com.example.moduloAcademicoPI.modelos.dtos.UsuarioDTO;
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
public class IMapaUsuarioDTOImpl implements IMapaUsuarioDTO {

    @Override
    public UsuarioDTO convertirADTO(Usuario usuario) {
        if ( usuario == null ) {
            return null;
        }

        UsuarioDTO usuarioDTO = new UsuarioDTO();

        usuarioDTO.setNombre( usuario.getNombre() );
        usuarioDTO.setCorreo( usuario.getCorreo() );
        usuarioDTO.setRol( usuario.getRol() );
        usuarioDTO.setContrasena( usuario.getContrasena() );

        return usuarioDTO;
    }

    @Override
    public List<UsuarioDTO> convertirListaDTO(List<Usuario> lista) {
        if ( lista == null ) {
            return null;
        }

        List<UsuarioDTO> list = new ArrayList<UsuarioDTO>( lista.size() );
        for ( Usuario usuario : lista ) {
            list.add( convertirADTO( usuario ) );
        }

        return list;
    }
}
