package com.example.vendorAvailability.service;

import com.example.vendorAvailability.entity.VendorBlockDate;
import com.example.vendorAvailability.entity.VendorBlockDateId;
import com.example.vendorAvailability.entity.VendorWorkingHours;
import com.example.vendorAvailability.repository.VendorBlockDateRepository;
import com.example.vendorAvailability.repository.VendorWorkingHoursRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class VendorAvailabilityServiceImpl implements VendorAvailabilityService {

    @Autowired
    private VendorWorkingHoursRepository workingHoursRepository;

    @Autowired
    private VendorBlockDateRepository blockDateRepository;

    // UPSERT working hours (update if exists, insert if not)
    @Override
    public VendorWorkingHours upsertWorkingHours(VendorWorkingHours workingHours) {

        Optional<VendorWorkingHours> existing =
                workingHoursRepository.findByVendorIdAndDayOfWeek(
                        workingHours.getVendorId(),
                        workingHours.getDayOfWeek()
                );

        if (existing.isPresent()) {

            VendorWorkingHours record = existing.get();

            record.setStartTime(workingHours.getStartTime());
            record.setEndTime(workingHours.getEndTime());
            record.setIsActive(workingHours.getIsActive());

            return workingHoursRepository.save(record);

        } else {

            return workingHoursRepository.save(workingHours);

        }
    }

    // Block a specific date
    @Override
    public VendorBlockDate blockDate(VendorBlockDate blockDate) {
        return blockDateRepository.save(blockDate);
    }

    // Get working hours
    @Override
    public List<VendorWorkingHours> getWorkingHours(Long vendorId) {
        return workingHoursRepository.findByVendorId(vendorId);
    }

    // Get blocked dates
    @Override
    public List<VendorBlockDate> getBlockedDates(Long vendorId) {
        return blockDateRepository.findByVendorId(vendorId);
    }

    // Delete blocked date (Composite Primary Key)
    @Override
    public void deleteBlockedDate(Long vendorId, LocalDate blockDate) {

        VendorBlockDateId id = new VendorBlockDateId(vendorId, blockDate);

        blockDateRepository.deleteById(id);
    }

    // Check vendor availability
    @Override
    public boolean isVendorAvailable(Long vendorId, LocalDate date) {

        // Check blocked dates
        List<VendorBlockDate> blocked =
                blockDateRepository.findByVendorIdAndBlockDate(vendorId, date);

        if (!blocked.isEmpty()) {
            return false;
        }

        // Check working hours
        DayOfWeek day = date.getDayOfWeek();

        Optional<VendorWorkingHours> working =
                workingHoursRepository.findByVendorIdAndDayOfWeek(
                        vendorId,
                        day.toString()
                );

        return working.isPresent();
    }
}