package com.example.demo.service;

import com.example.demo.model.Entrenador;
import com.example.demo.repository.EntrenadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EntrenadorService {

    @Autowired
    private EntrenadorRepository entrenadorRepository;

    public List<Entrenador> findAll() {
        return entrenadorRepository.findAll();
    }

    public Optional<Entrenador> findById(Long id) {
        return entrenadorRepository.findById(id);
    }

    public Entrenador save(Entrenador entrenador) {
        return entrenadorRepository.save(entrenador);
    }

    public Entrenador update(Long id, Entrenador entrenadorDetails) {
        return entrenadorRepository.findById(id).map(entrenador -> {
            entrenador.setNombre(entrenadorDetails.getNombre());
            entrenador.setEdad(entrenadorDetails.getEdad());
            entrenador.setMedallas(entrenadorDetails.getMedallas());
            return entrenadorRepository.save(entrenador);
        }).orElseThrow(() -> new RuntimeException("Entrenador no encontrado"));
    }

    public void delete(Long id) {
        entrenadorRepository.deleteById(id);
    }
}
