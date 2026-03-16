package com.example.vendorAvailability.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "vendor_block_dates")
@IdClass(VendorBlockDateId.class)
public class VendorBlockDate {

    @Id
    @Column(name = "vendor_id")
    private Long vendorId;

    @Id
    @Column(name = "block_date")
    private LocalDate blockDate;

    @Column(name = "reason")
    private String reason;

    // Foreign key relationship
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "vendor_id",
            referencedColumnName = "vendor_id",
            insertable = false,
            updatable = false
    )
    @JsonIgnore
    private Vendor vendor;

    public VendorBlockDate() {}

    public Long getVendorId() {
        return vendorId;
    }

    public void setVendorId(Long vendorId) {
        this.vendorId = vendorId;
    }

    public LocalDate getBlockDate() {
        return blockDate;
    }

    public void setBlockDate(LocalDate blockDate) {
        this.blockDate = blockDate;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public Vendor getVendor() {
        return vendor;
    }

    public void setVendor(Vendor vendor) {
        this.vendor = vendor;
        this.vendorId = vendor != null ? vendor.getVendorId() : null;
    }
}