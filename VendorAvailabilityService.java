package com.example.vendorAvailability.service;

import com.example.vendorAvailability.entity.VendorWorkingHours;
import com.example.vendorAvailability.entity.VendorBlockDate;

import java.time.LocalDate;
import java.util.List;

public interface VendorAvailabilityService {

    // Insert or update vendor working hours
    VendorWorkingHours upsertWorkingHours(VendorWorkingHours workingHours);

    // Block a specific date
    VendorBlockDate blockDate(VendorBlockDate blockDate);

    // Get all working hours of a vendor
    List<VendorWorkingHours> getWorkingHours(Long vendorId);

    // Get all blocked dates of a vendor
    List<VendorBlockDate> getBlockedDates(Long vendorId);

    // Delete a blocked date (vendorId + blockDate composite key)
    void deleteBlockedDate(Long vendorId, LocalDate blockDate);

    // Check if vendor is available on a specific date
    boolean isVendorAvailable(Long vendorId, LocalDate date);
}