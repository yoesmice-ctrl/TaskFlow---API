package com.taskflow.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Datos para crear una categoría")
public record CategoryRequestDTO(
        @Schema(description = "Nombre de la categoría (único)", example = "Salud")
        String name,
        @Schema(description = "Descripción de la categoría", example = "Citas y ejercicio")
        String description
) {
}