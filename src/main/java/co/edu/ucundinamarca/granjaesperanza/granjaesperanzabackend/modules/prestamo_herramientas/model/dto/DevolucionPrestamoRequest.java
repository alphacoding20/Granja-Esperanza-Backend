package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.util.List;

public record DevolucionPrestamoRequest(
        @NotEmpty(message = "Debe indicar al menos un detalle de préstamo a gestionar")
        @Valid
        List<ItemDevolucionRequest> items,

        @Valid
        NovedadDevolucionRequest novedad
) {
    public record ItemDevolucionRequest(
            @NotNull(message = "El id del detalle de préstamo es obligatorio")
            Integer idDetallePrestamo,

            @PositiveOrZero(message = "La cantidad devuelta no puede ser negativa")
            Integer cantidadDevuelta,

            @PositiveOrZero(message = "La cantidad perdida o dañada no puede ser negativa")
            Integer cantidadPerdidaDanada
    ) {
    }

    public record NovedadDevolucionRequest(
            @NotBlank(message = "La descripción de la novedad es obligatoria")
            String descripcion,

            List<String> urlsImagenes
    ) {
    }
}
