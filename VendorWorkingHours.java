package com.example.vendorAvailability.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "vendor_working_hours")
@IdClass(VendorWorkingHoursId.class)
public class VendorWorkingHours implements Serializable {

    @Id
    @Column(name = "vendor_id")
    private Long vendorId;

    @Id
    @Column(name = "day_of_week")
    private String dayOfWeek;

    @Column(name = "start_time")
    private LocalTime startTime;

    @Column(name = "end_time")
    private LocalTime endTime;

    @Column(name = "is_active")
    private Boolean isActive;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "vendor_id",
        referencedColumnName = "vendor_id",
        insertable = false,
        updatable = false
    )
    @JsonBackReference
    private Vendor vendor;

    public VendorWorkingHours() {}

    // getters
    public Long getVendorId() { return vendorId; }
    public String getDayOfWeek() { return dayOfWeek; }
    public LocalTime getStartTime() { return startTime; }
    public LocalTime getEndTime() { return endTime; }
    public Boolean getIsActive() { return isActive; }
    public Vendor getVendor() { return vendor; }

    // setters
    public void setVendorId(Long vendorId) { this.vendorId = vendorId; }
    public void setDayOfWeek(String dayOfWeek) { this.dayOfWeek = dayOfWeek; }
    public void setStartTime(LocalTime startTime) { this.startTime = startTime; }
    public void setEndTime(LocalTime endTime) { this.endTime = endTime; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }

    public void setVendor(Vendor vendor) {
        this.vendor = vendor;
        this.vendorId = vendor != null ? vendor.getVendorId() : null;
    }
}