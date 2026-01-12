package org.sw.retobackendsw.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record ClienteRequest(

        @NotBlank(message = "nombre es requerido")
        @Size(max = 100, message = "nombre máximo 100 caracteres")
        String nombre,

        @NotBlank(message = "apellido es requerido")
        @Size(max = 100, message = "apellido máximo 100 caracteres")
        String apellido,

        @NotNull(message = "edad es requerida")
        @Min(value = 0, message = "edad no puede ser negativa")
        @Max(value = 130, message = "edad debe ser razonable (<=130)")
        Integer edad,

        @NotNull(message = "fechaNacimiento es requerida")
        @Past(message = "fechaNacimiento debe ser una fecha pasada")
        LocalDate fechaNacimiento
) {}