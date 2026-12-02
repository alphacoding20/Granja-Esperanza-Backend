package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.dto;

import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.entity.EquipoEntity;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.entity.TipoMantenimiento;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

public record MantenimientoResponse (
        Integer id,
        EquipoResponseResumen equipo,
        OffsetDateTime fecha,
        TipoMantenimiento tipo,
        String descripcion,
        BigDecimal horasAlMantenimiento,
        List<ImagenMantenimientoResponseResumen> imagenes
){}
