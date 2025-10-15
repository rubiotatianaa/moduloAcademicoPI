package com.example.moduloAcademicoPI.controladores;

import com.example.moduloAcademicoPI.modelos.Grupo;
import com.example.moduloAcademicoPI.modelos.dtos.GrupoDTO;
import com.example.moduloAcademicoPI.servicios.GrupoServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/grupos")
public class GrupoControlador {

    // Conectamos el servicio
    @Autowired
    private GrupoServicio servicio;

    // POST Guardar un nuevo grupo
    @PostMapping
    public ResponseEntity<?> guardarGrupo(@RequestBody Grupo datosGrupo) {
        try {
            GrupoDTO grupoGuardado = servicio.guardarGrupo(datosGrupo);
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(grupoGuardado);
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Error al guardar el grupo: " + error.getMessage());
        }
    }

    // GET Listar todos los grupos
    @GetMapping
    public ResponseEntity<?> listarGrupos() {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(servicio.listarGrupos());
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Error al listar los grupos: " + error.getMessage());
        }
    }

    // GET Buscar grupo por ID
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarGrupoPorId(@PathVariable Integer id) {
        try {
            GrupoDTO grupoEncontrado = servicio.buscarGrupoPorId(id);
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(grupoEncontrado);
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Error al buscar el grupo: " + error.getMessage());
        }
    }
}
