package com.example.app.springboot_crud.dto;

import com.example.app.springboot_crud.validation.IsExistsDb;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public class ProductPatchDto {
    
    @IsExistsDb
    private String sku;

    @Size(min = 3, max = 20)
    private String name;

    @Min(value = 500, message = "{Min.producto.price}")
    private Integer price;

    private String description;

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
