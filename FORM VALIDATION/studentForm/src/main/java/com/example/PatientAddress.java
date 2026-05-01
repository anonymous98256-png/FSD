package com.example;

import jakarta.validation.constraints.*;

public class PatientAddress {

    @Size(min=3,max=40,message="Street must contain minimum 3 characters and maximum 40 characters")
    private String street;

    @NotNull(message="City cannot be empty")
    private String city;

    @NotBlank(message="State cannot be blank")
    private String state;

    @Pattern(regexp="^(India|USA|Canada|UK)$", message="Please select a valid country from the list.")
    private String country;

    @Min(value=1000,message="Pincode must be greater than or equal to 1000.")
    @Max(value=99999,message="Pincode must be less than or equal to 99999.")
    private int pincode;

    public String getStreet() { return street; }

    public void setStreet(String street) { this.street = street; }

    public String getCity() { return city; }

    public void setCity(String city) { this.city = city; }

    public String getState() { return state; }

    public void setState(String state) { this.state = state; }

    public String getCountry() { return country; }

    public void setCountry(String country) { this.country = country; }

    public int getPincode() { return pincode; }

    public void setPincode(int pincode) { this.pincode = pincode; }

}