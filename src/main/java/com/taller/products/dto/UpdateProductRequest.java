package com.taller.products.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class UpdateProductRequest {

  @NotBlank(message = "name is required")
  @Size(max = 120, message = "name must be <= 120 chars")
  private String name;

  @Size(max = 2000, message = "description must be <= 2000 chars")
  private String description;

  @NotNull(message = "price is required")
  @DecimalMin(value = "0.0", inclusive = false, message = "price must be > 0")
  private BigDecimal price;

  @NotNull(message = "stock is required")
  @Min(value = 0, message = "stock must be >= 0")
  
  private Integer stock;

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public BigDecimal getPrice() {
    return price;
  }

  public void setPrice(BigDecimal price) {
    this.price = price;
  }

  public Integer getStock() {
    return stock;
  }

  public void setStock(Integer stock) {
    this.stock = stock;
  }

}