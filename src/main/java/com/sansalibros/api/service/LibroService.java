package com.sansalibros.api.service;

import org.springframework.stereotype.Service;
import com.sansalibros.api.model.Libro;
import com.sansalibros.api.repository.LibroRepository;

import java.util.List;

@Service
public class LibroService {
    private final LibroRepository repo;

    public LibroService(LibroRepository repo) {
        this.repo = repo;
    }

    // GET /libros (con o sin search)
    public List<Libro> obtenerTodos(String search) {
        if (search != null && !search.isEmpty()) {
            return repo.findByTituloContainingIgnoreCaseOrAutorContainingIgnoreCase(search, search);
        }
        return repo.findAll();
    }

    // POST /crearLibro
    public Libro guardar(Libro libro) {
        return repo.save(libro);
    }

    // GET /libros/{autor}
    public List<Libro> porAutor(String autor) {
        return repo.findByAutor(autor);
    }
}
