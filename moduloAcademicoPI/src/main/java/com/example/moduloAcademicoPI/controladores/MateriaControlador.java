package com.example.moduloAcademicoPI.controladores;

import com.example.moduloAcademicoPI.modelos.Materia;
import com.example.moduloAcademicoPI.modelos.dtos.MateriaDTO;
import com.example.moduloAcademicoPI.servicios.MateriaServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/materias")
public class MateriaControlador {

    // Conectamos el servicio
    @Autowired
    MateriaServicio servicio;

    // POST → Guardar una nueva materia
    @PostMapping
    public ResponseEntity<?> guardarMateria(@RequestBody Materia datosMateria) {
        try {
            // Llamamos al servicio para guardar
            MateriaDTO materiaGuardada = servicio.guardarMateria(datosMateria);
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(materiaGuardada);
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Error al guardar la materia: " + error.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<?> buscartodaslasmaterias() {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(servicio.buscarTodasLasMaterias());
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Error al listar las materias: " + error.getMessage());
        }
    }
}
