package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.dto;

import java.util.List;

public record NovedadResponseResumen (
        Integer id,
        String descripcion,
        List<ImagenNovedadResponseResumen> imagenes
){
}
