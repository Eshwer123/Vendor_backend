package com.example.vendorAvailability.entity;

import java.io.Serializable;
import java.util.Objects;

public class VendorWorkingHoursId implements Serializable {

    private Long vendorId;
    private String dayOfWeek;

    public VendorWorkingHoursId() {}

    public VendorWorkingHoursId(Long vendorId, String dayOfWeek) {
        this.vendorId = vendorId;
        this.dayOfWeek = dayOfWeek;
    }

    public Long getVendorId() {
        return vendorId;
    }

    public String getDayOfWeek() {
        return dayOfWeek;
    }

    public void setVendorId(Long vendorId) {
        this.vendorId = vendorId;
    }

    public void setDayOfWeek(String dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        VendorWorkingHoursId that = (VendorWorkingHoursId) o;
        return Objects.equals(vendorId, that.vendorId) &&
               Objects.equals(dayOfWeek, that.dayOfWeek);
    }

    @Override
    public int hashCode() {
        return Objects.hash(vendorId, dayOfWeek);
    }
}