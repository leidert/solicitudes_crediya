package co.com.tanos.api.dto;

import co.com.tanos.model.application.enums.CreditType;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "UserResponse", description = "Respuesta del endpoint de usuario")
public record ApplicationResponse(
        @Schema(description = "nombres", example = "Leider ")
        Long dni,
        @Schema(description = "nombres", example = "Leider ")
        Long amount,
        @Schema(description = "apellidos", example = "Tanos")
        int term,
        @Schema(description = "fecha de nacimiento", example = "1/1/1111")
        CreditType creditType
) {}