package org.sw.retobackendsw.repository;

import org.sw.retobackendsw.dto.ClienteListadoResponse;
import org.sw.retobackendsw.dto.ClienteMetricasResponse;
import java.util.List;

public interface ClienteProcedureRepository {
    List<ClienteListadoResponse> spListarClientes();
    ClienteMetricasResponse spMetricasClientes();
}