package org.sw.retobackendsw.service;

import lombok.RequiredArgsConstructor;
import org.sw.retobackendsw.dto.ClienteListadoResponse;
import org.sw.retobackendsw.dto.ClienteMetricasResponse;
import org.sw.retobackendsw.dto.ClienteRequest;
import org.sw.retobackendsw.dto.ClienteCreadoResponse;
import org.sw.retobackendsw.exception.BusinessException;
import org.sw.retobackendsw.model.Cliente;
import org.sw.retobackendsw.repository.ClienteProcedureRepository;
import org.sw.retobackendsw.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;
    private final ClienteProcedureRepository clienteProcedureRepository;


    @Override
    @Transactional
    public ClienteCreadoResponse crear(ClienteRequest request) {

        validarEdadVsNacimiento(request.edad(), request.fechaNacimiento());

        Cliente cliente = Cliente.builder()
                .nombre(request.nombre().trim())
                .apellido(request.apellido().trim())
                .edad(request.edad())
                .fechaNacimiento(request.fechaNacimiento())
                .build();

        Cliente guardado = clienteRepository.save(cliente);
        return new ClienteCreadoResponse(guardado.getId());
    }

    @Override
    @Transactional
    public List<ClienteListadoResponse> listar() {
        return clienteProcedureRepository.spListarClientes();
    }

    @Override
    @Transactional
    public ClienteMetricasResponse metricas() {
        return clienteProcedureRepository.spMetricasClientes();
    }

    private void validarEdadVsNacimiento(Integer edad, LocalDate fechaNacimiento) {
        int edadCalculada = Period.between(fechaNacimiento, LocalDate.now()).getYears();
        if (Math.abs(edadCalculada - edad) > 1) {
            throw new BusinessException("La edad no coincide con la fecha de nacimiento.");
        }
    }


}