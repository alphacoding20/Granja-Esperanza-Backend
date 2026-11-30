package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.dto;

import jakarta.validation.constraints.NotBlank;

import java.util.List;

public record NovedadDesdeRegistroRequest(
        @NotBlank(message = "La descripción de la novedad es obligatoria")
        String descripcion,
        List<String> urlsImagenes
) {}
