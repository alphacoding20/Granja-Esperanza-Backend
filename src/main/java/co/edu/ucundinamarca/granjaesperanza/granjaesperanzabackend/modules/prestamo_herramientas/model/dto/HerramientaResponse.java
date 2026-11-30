package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.dto;

import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.entity.TipoHerramienta;

public record HerramientaResponse(
        Integer id,
        String nombre,
        TipoHerramienta tipoHerramienta,
        Integer cantidad,
        Integer disponibles,
        Boolean activo
) {}
