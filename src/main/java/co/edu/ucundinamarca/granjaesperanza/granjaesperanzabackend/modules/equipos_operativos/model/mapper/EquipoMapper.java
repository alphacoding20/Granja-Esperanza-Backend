package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.mapper;

import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.dto.EquipoRequest;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.dto.EquipoResponse;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.dto.EquipoResponseResumen;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.entity.CategoriaEntity;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.entity.EquipoEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EquipoMapper {

    private final CategoriaMapper categoriaMapper;

    public EquipoEntity toEntity(EquipoRequest request) {
        if (request == null) {
            return null;
        }

        CategoriaEntity categoria = new CategoriaEntity();
        categoria.setId(request.idCategoria());

        EquipoEntity entity = new EquipoEntity();
        entity.setCategoria(categoria);
        entity.setNombre(request.nombre());
        entity.setPlaca(request.placa());
        entity.setImagenUrl(request.imagenUrl());
        entity.setHorasAcumuladas(request.horasAcumuladas());
        entity.setHorasTotales(request.horasTotales());
        entity.setUmbralMantenimiento(request.umbralMantenimiento());

        return entity;
    }

    public EquipoResponse toResponse(EquipoEntity entity) {
        if (entity == null) {
            return null;
        }

        Integer idCategoria = entity.getCategoria() != null ? entity.getCategoria().getId() : null;

        return new EquipoResponse(
                entity.getId(),
                categoriaMapper.toResponseResumen(entity.getCategoria()),
                entity.getNombre(),
                entity.getPlaca(),
                entity.getImagenUrl(),
                entity.getEstado(),
                entity.getDisponible(),
                entity.getHorasAcumuladas(),
                entity.getHorasTotales(),
                entity.getUmbralMantenimiento()
        );
    }

    public EquipoResponseResumen toResponseResumen(EquipoEntity entity) {
        if (entity == null) {
            return null;
        }

        Integer idCategoria = entity.getCategoria() != null ? entity.getCategoria().getId() : null;

        return new EquipoResponseResumen(
                entity.getId(),
                entity.getNombre(),
                entity.getPlaca()
        );
    }

    public void updateEntityFromRequest(EquipoRequest request, EquipoEntity entity) {
        if (entity == null || request == null) {
            return;
        }

        CategoriaEntity categoria = new CategoriaEntity();
        categoria.setId(request.idCategoria());
        entity.setCategoria(categoria);
        entity.setNombre(request.nombre());
        entity.setPlaca(request.placa());
        entity.setImagenUrl(request.imagenUrl());
        entity.setHorasAcumuladas(request.horasAcumuladas());
        entity.setHorasTotales(request.horasTotales());
        entity.setUmbralMantenimiento(request.umbralMantenimiento());
    }
}
