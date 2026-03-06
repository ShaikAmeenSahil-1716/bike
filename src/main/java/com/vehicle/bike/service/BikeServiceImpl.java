package com.vehicle.bike.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.vehicle.bike.entity.Bike;
import com.vehicle.bike.exception.ResourceNotFoundException;
import com.vehicle.bike.repository.BikeRepository;

@Service
public class BikeServiceImpl implements BikeService {

    private static final Logger logger =
            LoggerFactory.getLogger(BikeServiceImpl.class);

    private final BikeRepository bikeRepository;
    private final EmailService emailService;

    public BikeServiceImpl(BikeRepository bikeRepository,
                           EmailService emailService) {
        this.bikeRepository = bikeRepository;
        this.emailService = emailService;
    }

    @Override
    @CacheEvict(value = "bikes", allEntries = true)
    public Bike saveBike(Bike bike) {

        logger.info("Saving bike: {}", bike.getName());

        Bike savedBike = bikeRepository.save(bike);

        emailService.sendEmail(
                "your_email@gmail.com",
                "New Bike Added",
                "Bike " + bike.getName() + " added successfully."
        );

        return savedBike;
    }

    @Override
    @Cacheable(value = "bikes")
    public Page<Bike> getAllBikes(Pageable pageable) {

        logger.info("Fetching bikes with pagination");
        return bikeRepository.findAll(pageable);
    }

    @Override
    @Cacheable(value = "bike", key = "#id")
    public Bike getBikeById(Long id) {

        logger.info("Fetching bike with id: {}", id);

        return bikeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Bike not found with id " + id));
    }

    @Override
    @CacheEvict(value = {"bikes", "bike"}, allEntries = true)
    public void deleteBike(Long id) {

        logger.warn("Deleting bike with id: {}", id);

        if (!bikeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Bike not found with id " + id);
        }

        bikeRepository.deleteById(id);
    }
}