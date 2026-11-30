package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.mapper;

import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.dto.HerramientaRequest;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.dto.HerramientaResponse;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.entity.HerramientaEntity;
import org.springframework.stereotype.Component;

@Component
public class HerramientaMapper {

    public HerramientaEntity toEntity(HerramientaRequest request) {
        if (request == null) {
            return null;
        }

        HerramientaEntity entity = new HerramientaEntity();
        entity.setNombre(request.nombre());
        entity.setTipo(request.tipoHerramienta());
        entity.setCantidad(request.cantidad());
        entity.setDisponibles(request.disponibles());

        return entity;
    }

    public HerramientaResponse toResponse(HerramientaEntity entity) {
        if (entity == null) {
            return null;
        }

        return new HerramientaResponse(
                entity.getId(),
                entity.getNombre(),
                entity.getTipo(),
                entity.getCantidad(),
                entity.getDisponibles(),
                entity.getActivo()
        );
    }

    public void updateEntityFromRequest(HerramientaRequest request, HerramientaEntity entity) {
        if (entity == null || request == null) {
            return;
        }

        entity.setNombre(request.nombre());
        entity.setTipo(request.tipoHerramienta());
        entity.setCantidad(request.cantidad());
        entity.setDisponibles(request.disponibles());
    }
}
