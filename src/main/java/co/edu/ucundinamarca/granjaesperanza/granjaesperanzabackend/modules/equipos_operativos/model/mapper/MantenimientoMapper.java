package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.mapper;

import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.dto.ImagenMantenimientoResponse;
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

    private final EquipoMapper equipoMapper;
    private final ImagenMantenimientoMapper imagenMantenimientoMapper;

    public MantenimientoEntity toEntity(MantenimientoRequest request) {
        if (request == null) {
            return null;
        }

        MantenimientoEntity entity = new MantenimientoEntity();
        entity.setFecha(request.fecha() != null ? request.fecha() : OffsetDateTime.now());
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

        List<ImagenMantenimientoResponse> imagenesResponse = new ArrayList<>();
        if (entity.getImagenes() != null) {
            for (var imagen : entity.getImagenes()) {
                ImagenMantenimientoResponse response = imagenMantenimientoMapper.toResponse(imagen);
                if (response != null) {
                    imagenesResponse.add(response);
                }
            }
        }

        return new MantenimientoResponse(
                entity.getId(),
                equipoMapper.toResponse(entity.getEquipo()),
                entity.getFecha().withOffsetSameInstant(ZoneOffset.ofHours(-5)),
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

        entity.setFecha(request.fecha() != null ? request.fecha() : entity.getFecha());
        entity.setTipo(request.tipo());
        entity.setDescripcion(request.descripcion());
        entity.setHorasAlMantenimiento(
                request.horasAlMantenimiento() != null
                        ? request.horasAlMantenimiento()
                        : entity.getHorasAlMantenimiento()
        );
    }
}