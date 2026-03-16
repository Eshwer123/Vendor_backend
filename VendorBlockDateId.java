package com.example.vendorAvailability.entity;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

public class VendorBlockDateId implements Serializable {

    private Long vendorId;
    private LocalDate blockDate;

    public VendorBlockDateId() {}

    public VendorBlockDateId(Long vendorId, LocalDate blockDate) {
        this.vendorId = vendorId;
        this.blockDate = blockDate;
    }

    public Long getVendorId() {
        return vendorId;
    }

    public LocalDate getBlockDate() {
        return blockDate;
    }

    public void setVendorId(Long vendorId) {
        this.vendorId = vendorId;
    }

    public void setBlockDate(LocalDate blockDate) {
        this.blockDate = blockDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        VendorBlockDateId that = (VendorBlockDateId) o;

        return Objects.equals(vendorId, that.vendorId) &&
               Objects.equals(blockDate, that.blockDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(vendorId, blockDate);
    }
}