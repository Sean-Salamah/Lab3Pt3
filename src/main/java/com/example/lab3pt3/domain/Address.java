package com.example.lab3pt3.domain;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long addressid;
    private String address1;
    private String address2;
    private String town;
    private String county;
    private String city;
    private String country ;
    private String eircode;

    @ManyToMany
    @JoinTable(
            name = "user_address",
            joinColumns = @JoinColumn(name = "address_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id"))
    @JsonManagedReference
    private List<User> users = new ArrayList<>();

    public Address(){

    }

    public Address(Long addressid, List<User> users, String eircode, String country, String city, String town, String county, String address2, String address1) {
        this.addressid = addressid;
        this.users = users;
        this.eircode = eircode;
        this.country = country;
        this.city = city;
        this.town = town;
        this.county = county;
        this.address2 = address2;
        this.address1 = address1;
    }

    public String getAddress1() {
        return address1;
    }

    public void setAddress1(String address1) {
        this.address1 = address1;
    }

    public String getTown() {
        return town;
    }

    public void setTown(String town) {
        this.town = town;
    }

    public String getAddress2() {
        return address2;
    }

    public void setAddress2(String address2) {
        this.address2 = address2;
    }

    public String getCounty() {
        return county;
    }

    public void setCounty(String county) {
        this.county = county;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getEircode() {
        return eircode;
    }

    public void setEircode(String eircode) {
        this.eircode = eircode;
    }

    public void setAddressidId(Long addressid) {
        this.addressid = addressid;
    }

    public Long getAddressidId() {
        return addressid;
    }

}
