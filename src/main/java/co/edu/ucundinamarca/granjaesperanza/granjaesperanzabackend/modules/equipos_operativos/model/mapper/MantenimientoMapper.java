package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.mapper;

import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.dto.ImagenMantenimientoResponse;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.dto.ImagenMantenimientoResponseResumen;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.dto.MantenimientoRequest;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.dto.MantenimientoResponse;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.entity.MantenimientoEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class MantenimientoMapper {

    private static final ZoneOffset ZONA_COLOMBIA = ZoneOffset.of("-05:00");

    private final EquipoMapper equipoMapper;
    private final ImagenMantenimientoMapper imagenMantenimientoMapper;

    public MantenimientoEntity toEntity(MantenimientoRequest request) {
        if (request == null) {
            return null;
        }

        MantenimientoEntity entity = new MantenimientoEntity();
        entity.setFecha(request.fecha() != null
                ? request.fecha().withOffsetSameInstant(ZONA_COLOMBIA)
                : OffsetDateTime.now(ZONA_COLOMBIA));
        entity.setTipo(request.tipo());
        entity.setDescripcion(request.descripcion());
        entity.setHorasAlMantenimiento(
                request.horasAlMantenimiento() != null
                        ? request.horasAlMantenimiento()
                        : BigDecimal.valueOf(0.0)
        );

        return entity;
    }

    public MantenimientoResponse toResponse(MantenimientoEntity entity) {
        if (entity == null) {
            return null;
        }

        List<ImagenMantenimientoResponseResumen> imagenesResponse = new ArrayList<>();
        if (entity.getImagenes() != null) {
            for (var imagen : entity.getImagenes()) {
                ImagenMantenimientoResponseResumen response = imagenMantenimientoMapper.toResponseResumen(imagen);
                if (response != null) {
                    imagenesResponse.add(response);
                }
            }
        }

        OffsetDateTime fechaCol = entity.getFecha() != null
                ? entity.getFecha().withOffsetSameInstant(ZONA_COLOMBIA)
                : null;

        return new MantenimientoResponse(
                entity.getId(),
                equipoMapper.toResponseResumen(entity.getEquipo()),
                fechaCol,
                entity.getTipo(),
                entity.getDescripcion(),
                entity.getHorasAlMantenimiento(),
                imagenesResponse
        );
    }

    public void updateEntityFromRequest(MantenimientoRequest request, MantenimientoEntity entity) {
        if (entity == null || request == null) {
            return;
        }

        if (request.fecha() != null) {
            entity.setFecha(request.fecha().withOffsetSameInstant(ZONA_COLOMBIA));
        }
        entity.setTipo(request.tipo());
        entity.setDescripcion(request.descripcion());
        entity.setHorasAlMantenimiento(
                request.horasAlMantenimiento() != null
                        ? request.horasAlMantenimiento()
                        : entity.getHorasAlMantenimiento()
        );
    }
}