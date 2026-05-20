package com.example.demo.config;

import com.example.demo.model.Entrenador;
import com.example.demo.model.Pokemon;
import com.example.demo.model.Region;
import com.example.demo.repository.EntrenadorRepository;
import com.example.demo.repository.PokemonRepository;
import com.example.demo.repository.RegionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private PokemonRepository pokemonRepository;

    @Autowired
    private EntrenadorRepository entrenadorRepository;

    @Autowired
    private RegionRepository regionRepository;

    @Override
    public void run(String... args) throws Exception {
        // Cargar Pokemons
        Pokemon p1 = new Pokemon();
        p1.setNombre("Pikachu");
        p1.setTipo("Eléctrico");
        p1.setNivel(25);

        Pokemon p2 = new Pokemon();
        p2.setNombre("Charmander");
        p2.setTipo("Fuego");
        p2.setNivel(10);

        pokemonRepository.saveAll(Arrays.asList(p1, p2));

        // Cargar Entrenadores
        Entrenador e1 = new Entrenador();
        e1.setNombre("Ash Ketchum");
        e1.setEdad(10);
        e1.setMedallas("Roca, Cascada");

        Entrenador e2 = new Entrenador();
        e2.setNombre("Misty");
        e2.setEdad(12);
        e2.setMedallas("Cascada");

        entrenadorRepository.saveAll(Arrays.asList(e1, e2));

        // Cargar Regiones
        Region r1 = new Region();
        r1.setNombre("Kanto");
        r1.setClima("Templado");

        Region r2 = new Region();
        r2.setNombre("Johto");
        r2.setClima("Variado");

        regionRepository.saveAll(Arrays.asList(r1, r2));

        System.out.println("Datos de prueba cargados correctamente por DataLoader!");
    }
}
