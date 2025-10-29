package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Model A - Restaurant
 * Predstavlja restoran/lanac restorana koji nudi dostavu hrane
 */
public class Restaurant {

    private Long id;
    private String name;
    private String cuisineType;
    private double rating;
    private List<String> deliveryPlatforms; // Glovo, Korpa, itd.
    private String address;
    private boolean isActive;

    // Konstruktor
    public Restaurant() {
        this.deliveryPlatforms = new ArrayList<>();
    }

    public Restaurant(Long id, String name, String cuisineType, double rating,
                      List<String> deliveryPlatforms, String address, boolean isActive) {
        this.id = id;
        this.name = name;
        this.cuisineType = cuisineType;
        this.rating = rating;
        this.deliveryPlatforms = deliveryPlatforms;
        this.address = address;
        this.isActive = isActive;
    }

    // Getters i Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCuisineType() {
        return cuisineType;
    }

    public void setCuisineType(String cuisineType) {
        this.cuisineType = cuisineType;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public List<String> getDeliveryPlatforms() {
        return deliveryPlatforms;
    }

    public void setDeliveryPlatforms(List<String> deliveryPlatforms) {
        this.deliveryPlatforms = deliveryPlatforms;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    @Override
    public String toString() {
        return "Restaurant{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", cuisineType='" + cuisineType + '\'' +
                ", rating=" + rating +
                ", deliveryPlatforms=" + deliveryPlatforms +
                ", address='" + address + '\'' +
                ", isActive=" + isActive +
                '}';
    }
}
