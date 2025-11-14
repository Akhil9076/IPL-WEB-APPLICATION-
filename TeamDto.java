package com.Auction.IPL.dto;

public class TeamDto {
    
    private String name;
    private String city;
    private String owner;

    // Default constructor
    public TeamDto() {
    }

    // All-args constructor
    public TeamDto(String name, String city, String owner) {
        this.name = name;
        this.city = city;
        this.owner = owner;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }
}
