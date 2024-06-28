package com.bnb.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TransferenciaRequestDto {

    @NotNull(message = "El importe no puede ser nulo")
    @DecimalMin(value = "0.01", message = "El importe debe ser mayor que 0")
    @DecimalMax(value = "1000000", message = "El importe no puede ser mayor a 1,000,000")
    private BigDecimal importe;

    @NotBlank(message = "La cuenta de destino no puede estar vacía")
    @Size(max = 50, message = "La cuenta de destino no puede exceder de 50 caracteres")
    private String cuentaDestino;

    @NotBlank(message = "El banco de destino no puede estar vacío")
    @Size(max = 50, message = "El banco de destino no puede exceder de 50 caracteres")
    private String codigoBancoDestino;

    @NotBlank(message = "El nombre de destino no puede estar vacío")
    @Size(max = 100, message = "El nombre de destino no puede exceder de 100 caracteres")
    private String nombreDestino;

    @NotBlank(message = "El banco de origen no puede estar vacío")
    @Size(max = 50, message = "El banco de origen no puede exceder de 50 caracteres")
    private String codigoBancoOrigen;

    @NotBlank(message = "La cuenta de origen no puede estar vacía")
    @Size(max = 50, message = "La cuenta de origen no puede exceder de 50 caracteres")
    private String cuentaOrigen;

    @NotBlank(message = "El nombre de origen no puede estar vacío")
    @Size(max = 100, message = "El nombre de origen no puede exceder de 100 caracteres")
    private String nombreOrigen;

    @Size(max = 200, message = "La glosa no puede exceder de 200 caracteres")
    private String glosa;

    @NotNull(message = "El id mls no puede estar vacío")
    private UUID idMls;
}
