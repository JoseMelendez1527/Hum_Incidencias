package com.example.hum_incidencias.controller;

import com.example.hum_incidencias.model.Salon;
import com.example.hum_incidencias.repository.SalonRepository;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/salones")
@CrossOrigin(origins = "*")
public class SalonController {

    private final SalonRepository salonRepository;

    public SalonController(SalonRepository salonRepository) {
        this.salonRepository = salonRepository;
    }

    @GetMapping
    public List<Salon> listarSalones() {
        return salonRepository.findAll();
    }
}