package com.example.demo.service;

import com.example.demo.model.Region;
import com.example.demo.repository.RegionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RegionService {

    @Autowired
    private RegionRepository regionRepository;

    public List<Region> findAll() {
        return regionRepository.findAll();
    }

    public Optional<Region> findById(Long id) {
        return regionRepository.findById(id);
    }

    public Region save(Region region) {
        return regionRepository.save(region);
    }

    public Region update(Long id, Region regionDetails) {
        return regionRepository.findById(id).map(region -> {
            region.setNombre(regionDetails.getNombre());
            region.setClima(regionDetails.getClima());
            return regionRepository.save(region);
        }).orElseThrow(() -> new RuntimeException("Region no encontrada"));
    }

    public void delete(Long id) {
        regionRepository.deleteById(id);
    }
}
