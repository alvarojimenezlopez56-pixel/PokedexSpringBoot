package com.example.demo.service;

import com.example.demo.model.Pokemon;
import com.example.demo.repository.PokemonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PokemonService {

    @Autowired
    private PokemonRepository pokemonRepository;

    public List<Pokemon> findAll() {
        return pokemonRepository.findAll();
    }

    public Optional<Pokemon> findById(Long id) {
        return pokemonRepository.findById(id);
    }

    public Pokemon save(Pokemon pokemon) {
        return pokemonRepository.save(pokemon);
    }

    public Pokemon update(Long id, Pokemon pokemonDetails) {
        return pokemonRepository.findById(id).map(pokemon -> {
            pokemon.setNombre(pokemonDetails.getNombre());
            pokemon.setTipo(pokemonDetails.getTipo());
            pokemon.setNivel(pokemonDetails.getNivel());
            return pokemonRepository.save(pokemon);
        }).orElseThrow(() -> new RuntimeException("Pokemon no encontrado"));
    }

    public void delete(Long id) {
        pokemonRepository.deleteById(id);
    }
}
