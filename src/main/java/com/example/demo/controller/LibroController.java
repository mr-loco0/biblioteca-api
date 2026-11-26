package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.model.Libro;
import com.example.demo.repository.LibroRepository;
import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
@RequestMapping("/libros")
public class LibroController {

    private final LibroRepository libroRepository;

    public LibroController(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    @GetMapping
    public List<Libro> listar() {
        return libroRepository.findAll();
    }

    @PostMapping
    public Libro guardar(@RequestBody Libro libro) {
        libro.setId(null);
        return libroRepository.save(libro);
    }
}
// por si se te olvida xd .\mvnw.cmd spring-boot:run
// Y para registrar libros desde la terminal: Invoke-RestMethod -Uri http://localhost:8080/libros -Method Post -ContentType "application/json" -Body '{"titulo":"Sapiens","autor":"Yuval Noah Harari","genero":"Historia","diasPrestamo":7}'