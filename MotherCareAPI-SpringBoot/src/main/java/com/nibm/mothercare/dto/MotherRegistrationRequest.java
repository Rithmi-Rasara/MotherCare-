package com.nibm.mothercare.dto;

/**
 * DTO for POST /api/mothers/register
 * Accepts JSON body from Android app via Retrofit @Body
 */
public class MotherRegistrationRequest {

    private String name;
    private String email;
    private String password;
    private String phone;
    private String address;
    private String dateOfBirth;

    public MotherRegistrationRequest() {}

    public String getName()        { return name; }
    public String getEmail()       { return email; }
    public String getPassword()    { return password; }
    public String getPhone()       { return phone; }
    public String getAddress()     { return address; }
    public String getDateOfBirth() { return dateOfBirth; }

    public void setName(String name)               { this.name = name; }
    public void setEmail(String email)             { this.email = email; }
    public void setPassword(String password)       { this.password = password; }
    public void setPhone(String phone)             { this.phone = phone; }
    public void setAddress(String address)         { this.address = address; }
    public void setDateOfBirth(String dateOfBirth) { this.dateOfBirth = dateOfBirth; }
}
