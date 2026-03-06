package com.vehicle.bike.controller;

import com.vehicle.bike.entity.Bike;
import com.vehicle.bike.service.BikeService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bikes")
public class BikeController {

    private final BikeService bikeService;

    public BikeController(BikeService bikeService) {
        this.bikeService = bikeService;
    }

    @PostMapping
    public ResponseEntity<Bike> addBike(@Valid @RequestBody Bike bike) {
        return ResponseEntity.ok(bikeService.saveBike(bike));
    }

    @GetMapping
    public Page<Bike> getAllBikes(Pageable pageable) {
        return bikeService.getAllBikes(pageable);
    }

    @GetMapping("/{id}")
    public Bike getBikeById(@PathVariable Long id) {
        return bikeService.getBikeById(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBike(@PathVariable Long id) {
        bikeService.deleteBike(id);
        return ResponseEntity.ok("Bike deleted successfully");
    }
}