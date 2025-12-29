package com.example.EmailNotificationService.dto;


public class ProductCreatedEvent {
    private String productId;
    private String name;
    private Double price;
    private Integer quantity;
    public ProductCreatedEvent() {
    }

    public ProductCreatedEvent(String productId,String name, Double price, Integer quantity) {
        this.productId=productId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
