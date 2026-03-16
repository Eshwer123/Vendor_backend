package com.example.vendorAvailability.repository;

import com.example.vendorAvailability.entity.VendorBlockDate;
import com.example.vendorAvailability.entity.VendorBlockDateId;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface VendorBlockDateRepository
        extends JpaRepository<VendorBlockDate, VendorBlockDateId> {

    // Find blocked dates by vendor
    List<VendorBlockDate> findByVendorId(Long vendorId);

    // Check if a date is blocked
    List<VendorBlockDate> findByVendorIdAndBlockDate(Long vendorId, LocalDate blockDate);

}