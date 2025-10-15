package com.example.moduloAcademicoPI.servicios;

import com.example.moduloAcademicoPI.modelos.Usuario;
import com.example.moduloAcademicoPI.modelos.dtos.UsuarioDTO;
import com.example.moduloAcademicoPI.modelos.mapas.IMapaUsuarioDTO;
import com.example.moduloAcademicoPI.repositorios.IUsuarioRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import static com.example.moduloAcademicoPI.ayudas.MensajeError.ERROR_GENERAL;
import static com.example.moduloAcademicoPI.ayudas.MensajeError.ERROR_USUARIO_NO_ENCONTRADO;

@Service
public class UsuarioServicio {

    //LLamar al repositorio
    //Inyectar la depedencia al repositorio
    @Autowired
    IUsuarioRepositorio repositorio;

    @Autowired
    IMapaUsuarioDTO mapa;


    //Funcion o servicio para guardar un usuario en BD
    public UsuarioDTO guardarUsuario(Usuario datosUsuario)throws Exception{
        try{

            return mapa.convertirADTO(repositorio.save(datosUsuario));

        }catch(Exception error){
            throw new Exception(ERROR_GENERAL.getDescripcion() +error.getMessage());

        }
    }

    public List<UsuarioDTO> buscarTodosLosUsuarios()throws Exception{
        try{
            return mapa.convertirListaDTO(repositorio.findAll());

        }catch(Exception error){
            throw new Exception(ERROR_GENERAL.getDescripcion()+error.getMessage());
        }
    }

    //servicio para buscar un usuario por ID
    public UsuarioDTO buscarUsuarioPorId(Integer id)throws Exception{
        try{
            Optional<Usuario> usuarioQueEstoyBuscando=this.repositorio.findById(id);
            if(usuarioQueEstoyBuscando.isPresent()){ //SI SI ESTA
                return mapa.convertirADTO(usuarioQueEstoyBuscando.get());
            }else{ //SI NO ESTA
                throw new Exception(ERROR_USUARIO_NO_ENCONTRADO.getDescripcion());
            }
        }catch(Exception error){
            throw new Exception(ERROR_GENERAL.getDescripcion()+error.getMessage());
        }
    }

    //Servicio para buscar por correo
    public UsuarioDTO buscarUsuarioPorCorreo(String correo)throws Exception{
        try{
            Optional<Usuario> usuarioBuscado =this.repositorio.findByCorreo(correo);
            if(usuarioBuscado.isPresent()){
                return mapa.convertirADTO(usuarioBuscado.get());
            }else{
                throw new Exception(ERROR_GENERAL.getDescripcion());
            }
        }catch(Exception error){
            throw new Exception(ERROR_GENERAL.getDescripcion()+error.getMessage());
        }
    }

    //servicio para buscar por nombre
    public List<UsuarioDTO> buscarUsuariosConNombre(String nombre)throws Exception{
        try{
            return mapa.convertirListaDTO(repositorio.findByNombreContaining(nombre));
        }catch(Exception error){
            throw new Exception(ERROR_GENERAL.getDescripcion()+error.getMessage());
        }
    }
}
