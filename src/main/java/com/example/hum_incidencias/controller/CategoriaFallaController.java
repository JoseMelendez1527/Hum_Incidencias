package com.example.hum_incidencias.controller;

import com.example.hum_incidencias.model.CategoriaFalla;
import com.example.hum_incidencias.repository.CategoriaFallaRepository;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
@CrossOrigin(origins = "*")
public class CategoriaFallaController {

    private final CategoriaFallaRepository categoriaFallaRepository;

    public CategoriaFallaController(CategoriaFallaRepository categoriaFallaRepository) {
        this.categoriaFallaRepository = categoriaFallaRepository;
    }

    @GetMapping
    public List<CategoriaFalla> listarCategorias() {
        return categoriaFallaRepository.findAll();
    }
}