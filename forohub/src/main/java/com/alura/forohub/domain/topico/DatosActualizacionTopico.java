package com.alura.forohub.domain.topico;

import jakarta.validation.constraints.NotNull;

public record DatosActualizacionTopico(
        @NotNull Long id,
        String titulo,
        String mensaje,
        String fecha_creacion,
        Status status,
        String autor,
        String curso
) {
}
