package org.sw.retobackendsw.dto;

import java.time.LocalDate;

public record ClienteListadoResponse(
        Long id,
        String nombre,
        String apellido,
        Integer edad,
        LocalDate fechaNacimiento,
        LocalDate fechaProbableMuerte
) {}