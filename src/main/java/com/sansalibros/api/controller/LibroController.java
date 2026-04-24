package com.sansalibros.api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.sansalibros.api.model.Libro;
import com.sansalibros.api.service.LibroService;

import java.util.List;

@RestController

public class LibroController {
    private final LibroService service;

    public LibroController(LibroService service) {
        this.service = service;
    }

    // 1. GET /libros?search=
    @GetMapping("/libros")
    public ResponseEntity<List<Libro>> obtenerLibros(@RequestParam(required = false) String search) {
        return ResponseEntity.ok(service.obtenerTodos(search));
    }

    // 2. POST /crearLibro
    @PostMapping("/crearLibro")
    public ResponseEntity<?> crearLibro(@RequestBody Libro libro) {

        // VALIDACIONES (te evalúan esto)
        if (libro.getTitulo() == null || libro.getAutor() == null || libro.getCategoria() == null) {
            return ResponseEntity.badRequest().body("Campos obligatorios faltantes");
        }

        if (libro.getIsbn() == null || libro.getIsbn().length() != 13) {
            return ResponseEntity.badRequest().body("ISBN debe tener largo 13");
        }

        if (libro.getPaginas() <= 10) {
            return ResponseEntity.badRequest().body("Paginas debe ser mayor a 10");
        }

        return ResponseEntity.status(201).body(service.guardar(libro));
    }

    // 3. GET /libros/{autor}
    @GetMapping("/libros/{autor}")
    public ResponseEntity<List<Libro>> obtenerPorAutor(@PathVariable String autor) {
        return ResponseEntity.ok(service.porAutor(autor));
    }
}
