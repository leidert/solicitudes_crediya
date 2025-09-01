package co.com.tanos.api.dto;

import co.com.tanos.model.application.enums.CreditType;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "UserRequest", description = "DTO para crear usuario")
public record ApplicationRequest(

        @Schema(description = "nombres", example = "Leider ")
        Long dni,
        @Schema(description = "nombres", example = "Leider ")
        Long amount,
        @Schema(description = "apellidos", example = "Tanos")
        int term,
        @Schema(description = "fecha de nacimiento", example = "1/1/1111")
        CreditType creditType,
        @Schema(description = "direccion fisica", example = "555# abc")
       String status,
        @Schema(description = "numero de telefono", example = "+57 7777777")
       String detail
) {}