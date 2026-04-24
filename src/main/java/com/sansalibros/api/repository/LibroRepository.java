package com.sansalibros.api.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.sansalibros.api.model.Libro;

import java.util.List;

public interface LibroRepository extends MongoRepository<Libro, String> {

    // Buscar por autor exacto
    List<Libro> findByAutor(String autor);

    // Buscar por texto (titulo o autor, parcial e ignorando mayúsculas)
    List<Libro> findByTituloContainingIgnoreCaseOrAutorContainingIgnoreCase(String titulo, String autor);
}
