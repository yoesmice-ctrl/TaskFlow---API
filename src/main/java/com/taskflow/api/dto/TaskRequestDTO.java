package com.taskflow.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Datos para crear o actualizar una tarea")
public record TaskRequestDTO(
        @Schema(description = "Título de la tarea", example = "Diseñar DTOs REST")
        String title,
        @Schema(description = "Descripción de la tarea", example = "Implementar Java Records y ResponseEntity en TaskFlow API")
        String description
) {
}