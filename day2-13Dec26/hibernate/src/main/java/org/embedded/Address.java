package org.embedded;

import jakarta.persistence.Embeddable;

@Embeddable
public class Address {

    private int pincode;
    private String city;

    public Address(int pincode, String city) {
        this.pincode = pincode;
        this.city = city;
    }

    public Address() {
    }

    public int getPincode() {
        return pincode;
    }

    public void setPincode(int pincode) {
        this.pincode = pincode;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}
