package com.vehicle.bike.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.vehicle.bike.entity.Bike;

public interface BikeRepository extends JpaRepository<Bike, Long> {
}