package com.example.vendorAvailability.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name = "vendors")
public class Vendor implements Serializable {

    @Id
    @Column(name = "vendor_id")
    private Long vendorId;

    @Column(name = "vendor_name")
    private String vendorName;

    @OneToMany(mappedBy = "vendor", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<VendorWorkingHours> workingHours = new ArrayList<>();

    public Vendor() {}

    public Long getVendorId() { return vendorId; }
    public void setVendorId(Long vendorId) { this.vendorId = vendorId; }

    public String getVendorName() { return vendorName; }
    public void setVendorName(String vendorName) { this.vendorName = vendorName; }

    public List<VendorWorkingHours> getWorkingHours() { return workingHours; }
    public void setWorkingHours(List<VendorWorkingHours> workingHours) {
        this.workingHours = workingHours;
    }
}