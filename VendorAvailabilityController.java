package com.example.vendorAvailability.controller;

import com.example.vendorAvailability.entity.VendorBlockDate;
import com.example.vendorAvailability.entity.VendorWorkingHours;
import com.example.vendorAvailability.service.VendorAvailabilityService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/vendor")
public class VendorAvailabilityController {

    private final VendorAvailabilityService vendorAvailabilityService;

    public VendorAvailabilityController(VendorAvailabilityService vendorAvailabilityService) {
        this.vendorAvailabilityService = vendorAvailabilityService;
    }

    // Save working hours
    @PostMapping(value="/working-hours", consumes="application/json")
    public ResponseEntity<VendorWorkingHours> upsertWorkingHours(
            @RequestBody VendorWorkingHours workingHours) {

        VendorWorkingHours saved =
                vendorAvailabilityService.upsertWorkingHours(workingHours);

        return ResponseEntity.ok(saved);
    }

    // Block date
    @PostMapping(value="/block-date", consumes="application/json")
    public ResponseEntity<VendorBlockDate> blockDate(
            @RequestBody VendorBlockDate blockDate) {

        return ResponseEntity.ok(
                vendorAvailabilityService.blockDate(blockDate)
        );
    }

    // Get working hours
    @GetMapping("/working-hours/{vendorId}")
    public ResponseEntity<List<VendorWorkingHours>> getWorkingHours(
            @PathVariable Long vendorId) {

        return ResponseEntity.ok(
                vendorAvailabilityService.getWorkingHours(vendorId)
        );
    }

    // Get blocked dates
    @GetMapping("/blocked-dates/{vendorId}")
    public ResponseEntity<List<VendorBlockDate>> getBlockedDates(
            @PathVariable Long vendorId) {

        return ResponseEntity.ok(
                vendorAvailabilityService.getBlockedDates(vendorId)
        );
    }

    // Delete blocked date (Composite Key)
    @DeleteMapping("/block-date")
    public ResponseEntity<Void> deleteBlockedDate(
            @RequestParam Long vendorId,
            @RequestParam String blockDate) {

        LocalDate date = LocalDate.parse(blockDate);

        vendorAvailabilityService.deleteBlockedDate(vendorId, date);

        return ResponseEntity.ok().build();
    }

    // Check availability
    @GetMapping("/availability")
    public ResponseEntity<Boolean> checkAvailability(
            @RequestParam Long vendorId,
            @RequestParam String date) {

        LocalDate localDate = LocalDate.parse(date);

        return ResponseEntity.ok(
                vendorAvailabilityService.isVendorAvailable(vendorId, localDate)
        );
    }
}