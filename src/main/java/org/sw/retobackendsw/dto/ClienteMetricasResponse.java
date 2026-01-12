package org.sw.retobackendsw.dto;

public record ClienteMetricasResponse(
        double promedioEdad,
        double desviacionEstandarEdad,
        long totalClientes
) {}