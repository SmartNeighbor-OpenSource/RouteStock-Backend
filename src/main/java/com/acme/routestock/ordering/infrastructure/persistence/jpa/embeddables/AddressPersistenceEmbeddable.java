package com.acme.routestock.ordering.infrastructure.persistence.jpa.embeddables;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class AddressPersistenceEmbeddable {

    @Column(name = "delivery_street")
    private String street;

    @Column(name = "delivery_district")
    private String district;

    @Column(name = "delivery_reference")
    private String reference;

    public AddressPersistenceEmbeddable() {
    }

    public AddressPersistenceEmbeddable(String street, String district, String reference) {
        this.street = street;
        this.district = district;
        this.reference = reference;
    }

    public String getStreet() { return street; }
    public void setStreet(String street) { this.street = street; }
    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }
    public String getReference() { return reference; }
    public void setReference(String reference) { this.reference = reference; }
}
