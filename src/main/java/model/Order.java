package model;

import java.time.LocalDateTime;

/**
 * Model B - Order (Narudžba)
 * Predstavlja narudžbu hrane od strane kupca
 * Relacija: N:1 sa Restaurant (više narudžbi može biti iz jednog restorana)
 */
public class Order {

    private Long id;
    private String customerName;
    private Long restaurantId; // Veza sa Restaurant modelom
    private String restaurantName; // Za lakši prikaz
    private String items;
    private String deliveryAddress;
    private String status; // PENDING, CONFIRMED, DELIVERED, CANCELLED
    private String deliveryPlatform; // Glovo, Korpa
    private LocalDateTime orderTime;
    private double totalPrice;

    // Konstruktor
    public Order() {
        this.orderTime = LocalDateTime.now();
        this.status = "PENDING";
    }

    public Order(Long id, String customerName, Long restaurantId, String restaurantName,
                 String items, String deliveryAddress, String status,
                 String deliveryPlatform, double totalPrice) {
        this.id = id;
        this.customerName = customerName;
        this.restaurantId = restaurantId;
        this.restaurantName = restaurantName;
        this.items = items;
        this.deliveryAddress = deliveryAddress;
        this.status = status;
        this.deliveryPlatform = deliveryPlatform;
        this.orderTime = LocalDateTime.now();
        this.totalPrice = totalPrice;
    }

    // Getters i Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Long getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(Long restaurantId) {
        this.restaurantId = restaurantId;
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public void setRestaurantName(String restaurantName) {
        this.restaurantName = restaurantName;
    }

    public String getItems() {
        return items;
    }

    public void setItems(String items) {
        this.items = items;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDeliveryPlatform() {
        return deliveryPlatform;
    }

    public void setDeliveryPlatform(String deliveryPlatform) {
        this.deliveryPlatform = deliveryPlatform;
    }

    public LocalDateTime getOrderTime() {
        return orderTime;
    }

    public void setOrderTime(LocalDateTime orderTime) {
        this.orderTime = orderTime;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", customerName='" + customerName + '\'' +
                ", restaurantId=" + restaurantId +
                ", restaurantName='" + restaurantName + '\'' +
                ", items='" + items + '\'' +
                ", deliveryAddress='" + deliveryAddress + '\'' +
                ", status='" + status + '\'' +
                ", deliveryPlatform='" + deliveryPlatform + '\'' +
                ", orderTime=" + orderTime +
                ", totalPrice=" + totalPrice +
                '}';
    }
}
