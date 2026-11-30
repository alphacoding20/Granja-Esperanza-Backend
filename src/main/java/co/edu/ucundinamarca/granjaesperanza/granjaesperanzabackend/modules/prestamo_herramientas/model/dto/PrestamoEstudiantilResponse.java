package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.dto;

import java.time.OffsetDateTime;
import java.util.List;

public record PrestamoEstudiantilResponse(
        Integer id,
        String cedula,
        OffsetDateTime fechaPrestamo,
        Boolean devuelto,
        OffsetDateTime fechaDevolucion,
        List<DetallePrestamoResponse> detalles,
        List<NovedadPrestamoResponse> novedades
) {
    public record DetallePrestamoResponse(
            Integer id,
            Integer idHerramienta,
            String nombreHerramienta,
            Integer cantidadPrestada,
            Integer cantidadDevuelta,
            Integer cantidadPerdidaDanada,
            Integer cantidadPendiente
    ) {
    }

    public record NovedadPrestamoResponse(
            Integer id,
            String descripcion,
            List<ImagenNovedadPrestamoResponse> imagenes
    ) {
    }

    public record ImagenNovedadPrestamoResponse(
            Integer id,
            String url
    ) {
    }
}
