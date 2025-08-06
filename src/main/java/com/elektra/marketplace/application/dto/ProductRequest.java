package com.elektra.marketplace.application.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record ProductRequest (
    @Size(min = 1, max = 255, message = "El nombre del producto debe tener entre 1 y 255 caracteres")
    @NotBlank(message = "El nombre del producto es obligatorio")
    String name,
    @Size(min = 1, max = 255, message = "La descripción no debe de exceder los 255 caracteres")
    @NotBlank(message = "La descripción del producto es obligatoria")
    String description,
    @NotNull(message = "El precio del producto es obligatorio") 
    @Positive(message = "El precio del producto debe ser mayor a 0")
    BigDecimal price,
    @NotNull(message = "El stock del producto es obligatorio") 
    @Positive(message = "El stock del producto debe ser mayor a 0")
    Integer stock,
    @NotBlank(message = "La categoría del producto es obligatoria")
    @Size(min = 1, max = 255, message = "La categoría del producto debe tener entre 1 y 255 caracteres")
    String category
){}

