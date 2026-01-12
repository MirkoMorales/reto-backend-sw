package org.sw.retobackendsw.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;
import org.sw.retobackendsw.dto.ClienteListadoResponse;
import org.sw.retobackendsw.dto.ClienteMetricasResponse;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

@Repository
public class ClienteProcedureRepositoryImpl implements ClienteProcedureRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @Transactional(readOnly = true)
    public List<ClienteListadoResponse> spListarClientes() {

        StoredProcedureQuery sp = entityManager.createStoredProcedureQuery("sp_listar_clientes");
        sp.execute();

        @SuppressWarnings("unchecked")
        List<Object[]> rows = sp.getResultList();

        return rows.stream().map(r -> new ClienteListadoResponse(
                ((Number) r[0]).longValue(),
                (String) r[1],
                (String) r[2],
                ((Number) r[3]).intValue(),
                toLocalDate(r[4]),
                toLocalDate(r[5])
        )).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ClienteMetricasResponse spMetricasClientes() {

        StoredProcedureQuery sp = entityManager.createStoredProcedureQuery("sp_metricas_clientes");
        sp.execute();

        Object result = sp.getSingleResult();
        Object[] row = (Object[]) result;

        double promedio = toDouble(row[0]);
        double desviacion = toDouble(row[1]);
        long total = ((Number) row[2]).longValue();

        return new ClienteMetricasResponse(promedio, desviacion, total);
    }

    private LocalDate toLocalDate(Object value) {
        if (value == null) return null;
        if (value instanceof Date d) return d.toLocalDate();
        if (value instanceof java.sql.Timestamp ts) return ts.toLocalDateTime().toLocalDate();
        // fallback
        return LocalDate.parse(value.toString());
    }

    private double toDouble(Object value) {
        if (value == null) return 0.0;
        if (value instanceof BigDecimal bd) return bd.doubleValue();
        if (value instanceof Number n) return n.doubleValue();
        return Double.parseDouble(value.toString());
    }
}