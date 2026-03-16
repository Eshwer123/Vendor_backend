package com.example.vendorAvailability.repository;

import com.example.vendorAvailability.entity.VendorWorkingHours;
import com.example.vendorAvailability.entity.VendorWorkingHoursId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VendorWorkingHoursRepository extends JpaRepository<VendorWorkingHours, VendorWorkingHoursId> {

    // Get all working hours of a vendor
    List<VendorWorkingHours> findByVendorId(Long vendorId);

    // Find working hours for a specific vendor and day
    Optional<VendorWorkingHours> findByVendorIdAndDayOfWeek(Long vendorId, String dayOfWeek);
}
