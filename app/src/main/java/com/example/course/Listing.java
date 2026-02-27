package com.example.course;


import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "listings")
public class Listing {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String userId;
    private String country;
    private String city;
    private String street;
    private String house;
    private String photoPath;
    private String contact; // новое поле

    // Конструктор с новым полем
    public Listing(String userId, String country, String city, String street, String house, String photoPath, String contact) {
        this.userId = userId;
        this.country = country;
        this.city = city;
        this.street = street;
        this.house = house;
        this.photoPath = photoPath;
        this.contact = contact;
    }

    // Геттеры и сеттеры (добавьте для contact)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getStreet() { return street; }
    public void setStreet(String street) { this.street = street; }

    public String getHouse() { return house; }
    public void setHouse(String house) { this.house = house; }

    public String getPhotoPath() { return photoPath; }
    public void setPhotoPath(String photoPath) { this.photoPath = photoPath; }

    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }

    public String getFullAddress() {
        return country + ", " + city + ", " + street + ", " + house;
    }
}