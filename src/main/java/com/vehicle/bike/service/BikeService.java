package com.vehicle.bike.service;

import com.vehicle.bike.entity.Bike;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BikeService {

    Bike saveBike(Bike bike);

    Page<Bike> getAllBikes(Pageable pageable);

    Bike getBikeById(Long id);

    void deleteBike(Long id);
}