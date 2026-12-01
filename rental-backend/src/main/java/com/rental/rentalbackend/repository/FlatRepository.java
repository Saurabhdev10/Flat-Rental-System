package com.rental.rentalbackend.repository;

import com.rental.rentalbackend.entity.Flat;
import com.rental.rentalbackend.enums.FlatStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FlatRepository extends JpaRepository<Flat,Long> {
    List<Flat> findByOwnerId(Long ownerId);

    List<Flat> findByStatus(FlatStatus status);
}
