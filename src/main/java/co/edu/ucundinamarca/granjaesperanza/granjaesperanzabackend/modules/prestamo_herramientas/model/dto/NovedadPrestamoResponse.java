package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.dto;

import java.time.OffsetDateTime;
import java.util.List;

public record NovedadPrestamoResponse(
        Integer id,
        Integer idPrestamoEstudiantil,
        String cedulaEstudiante,
        OffsetDateTime fechaPrestamo,
        String descripcion,
        List<ImagenNovedadPrestamoResponse> imagenes
) {
    public record ImagenNovedadPrestamoResponse(
            Integer id,
            String url
    ) {}
}
