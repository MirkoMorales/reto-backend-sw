package org.sw.retobackendsw.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.sw.retobackendsw.dto.*;
import org.sw.retobackendsw.exception.ForcedErrorException;
import org.sw.retobackendsw.service.ClienteService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Validated
@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<ClienteCreadoResponse> crear(
            @Valid @RequestBody ClienteRequest request,
            @RequestParam(name = "forceError", required = false, defaultValue = "false") boolean forceError
    ) {
        if (forceError) {
            throw new ForcedErrorException("Error interno simulado (POST clientes).");
        }
        ClienteCreadoResponse creado = clienteService.crear(request);
        return ApiResponse.ok("Registro exitoso.", creado);
    }

    @GetMapping
    public ApiResponse<List<ClienteListadoResponse>> listar(
            @RequestParam(name = "limit", required = false, defaultValue = "100")
            @Min(value = 1, message = "limit debe ser >= 1")
            @Max(value = 1000, message = "limit debe ser <= 1000")
            int limit,

            @RequestParam(name = "forceError", required = false, defaultValue = "false") boolean forceError
    ) {
        if (forceError) {
            throw new ForcedErrorException("Error interno simulado (GET clientes).");
        }
        // Si aún no aplicas limit en el SP, igual sirve para el caso 422.
        return ApiResponse.ok("Consulta exitosa.", clienteService.listar());
    }


    @GetMapping("/metricas")
    public ApiResponse<ClienteMetricasResponse> metricas(
            @RequestParam(name = "minEdad", required = false, defaultValue = "0")
            @Min(value = 0, message = "minEdad no puede ser negativa")
            int minEdad,

            @RequestParam(name = "forceError", required = false, defaultValue = "false") boolean forceError
    ) {
        if (forceError) {
            throw new ForcedErrorException("Error interno simulado (GET métricas).");
        }

        return ApiResponse.ok("Consulta exitosa.", clienteService.metricas());
    }
}