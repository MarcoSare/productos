package org.marco.productos.dto;

import jakarta.validation.constraints.*;

public record ProductoRequest(
        @NotBlank(message = "El nombre es requerido")
        @Size(min = 1, max = 30, message = "El nombre no debe tener más de 30 caracteres")
        String nombre,
        @NotBlank(message = "La descripcion es requerida")
        @Size(min = 1, max = 30, message = "La descripcion no debe tener más de 30 caracteres")
        String descripcion,
        @NotNull(message = "El precio es requerido")
        @Positive(message = "El precio debe ser positivo")
        Double precio,
        @NotNull(message = "El stock es requerido")
        @Min(value = 0, message = "El stock debe ser positivo o 0")
        Integer stock
) {

}
