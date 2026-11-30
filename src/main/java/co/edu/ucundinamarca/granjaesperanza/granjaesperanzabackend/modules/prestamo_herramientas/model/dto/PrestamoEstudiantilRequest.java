package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.time.OffsetDateTime;
import java.util.List;

public record PrestamoEstudiantilRequest(
        @NotBlank(message = "La cédula es obligatoria")
        @Size(max = 20, message = "La cédula no debe superar los 20 caracteres")
        String cedula,
        OffsetDateTime fechaPrestamo,
        OffsetDateTime fechaDevolucion,
        Boolean devuelto,
        @NotEmpty(message = "Debe incluir al menos una herramienta en el préstamo")
        @Valid
        List<DetallePrestamoItemRequest> detalles
) {
        public record DetallePrestamoItemRequest(
                @NotNull(message = "El id de la herramienta es obligatorio")
                Integer idHerramienta,

                @NotNull(message = "La cantidad es obligatoria")
                @Positive(message = "La cantidad debe ser mayor a 0")
                Integer cantidad
        ) {}
}
