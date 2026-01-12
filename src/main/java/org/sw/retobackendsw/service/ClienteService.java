package org.sw.retobackendsw.service;

import org.sw.retobackendsw.dto.ClienteCreadoResponse;
import org.sw.retobackendsw.dto.ClienteListadoResponse;
import org.sw.retobackendsw.dto.ClienteMetricasResponse;
import org.sw.retobackendsw.dto.ClienteRequest;
import java.util.List;

public interface ClienteService {
    ClienteCreadoResponse crear(ClienteRequest request);

    List<ClienteListadoResponse> listar();
    ClienteMetricasResponse metricas();
}