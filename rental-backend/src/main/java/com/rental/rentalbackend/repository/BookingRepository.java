package com.rental.rentalbackend.repository;

import com.rental.rentalbackend.entity.Booking;
import com.rental.rentalbackend.enums.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

        List<Booking> findByTenantId(Long tenantId);

        List<Booking> findByFlatOwnerId(Long ownerId);

        List<Booking> findByFlatId(Long flatId);

        boolean existsByFlatIdAndTenantIdAndStatus(Long flatId, Long tenantId, BookingStatus status);
}
