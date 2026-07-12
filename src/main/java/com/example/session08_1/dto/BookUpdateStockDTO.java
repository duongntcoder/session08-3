package com.example.session08_1.dto;

import jakarta.validation.constraints.Min;

public class BookUpdateStockDTO {

    @Min(value = 0, message = "Stock must be greater than or equal to 0")
    private Integer stock;

    public BookUpdateStockDTO() {
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }
}