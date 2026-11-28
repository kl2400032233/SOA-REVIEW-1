package com.klu.springmvc.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;

public class SpecialDishRequest {
    @NotBlank(message = "Dish name is required")
    @Size(max = 120, message = "Dish name must be at most 120 characters")
    private String dishName;
    @Size(max = 1000, message = "Description must be at most 1000 characters")
    private String description;
    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.01", message = "Price must be greater than zero")
    private BigDecimal price;
    @Size(max = 500, message = "Image URL must be at most 500 characters")
    private String imageUrl;
    private LocalDate dishDate;
    private Boolean available;

    public String getDishName() { return dishName; }
    public void setDishName(String dishName) { this.dishName = dishName; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public LocalDate getDishDate() { return dishDate; }
    public void setDishDate(LocalDate dishDate) { this.dishDate = dishDate; }
    public Boolean getAvailable() { return available; }
    public void setAvailable(Boolean available) { this.available = available; }
}
