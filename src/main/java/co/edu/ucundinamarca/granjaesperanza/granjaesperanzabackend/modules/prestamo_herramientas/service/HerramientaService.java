package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.service;

import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.dto.HerramientaRequest;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.dto.HerramientaResponse;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.entity.HerramientaEntity;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.mapper.HerramientaMapper;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.repository.TipoHerramientaJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HerramientaService {

    private final TipoHerramientaJpaRepository tipoHerramientaJpaRepository;
    private final HerramientaMapper tipoHerramientaMapper;

    public HerramientaResponse crearHerramienta(HerramientaRequest request) {
        HerramientaEntity entity = tipoHerramientaMapper.toEntity(request);
        HerramientaEntity guardado = tipoHerramientaJpaRepository.save(entity);
        return tipoHerramientaMapper.toResponse(guardado);
    }

    public HerramientaResponse consultarHerramienta(Integer id) {
        HerramientaEntity entity = tipoHerramientaJpaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tipo de herramienta no encontrado con ID: " + id));
        return tipoHerramientaMapper.toResponse(entity);
    }

    public List<HerramientaResponse> obtenerTodasLasHerramientas() {
        return tipoHerramientaJpaRepository.findAll().stream()
                .map(tipoHerramientaMapper::toResponse)
                .collect(Collectors.toList());
    }

    public HerramientaResponse actualizarHerramienta(Integer id, HerramientaRequest request) {
        HerramientaEntity existente = tipoHerramientaJpaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tipo de herramienta no encontrado con ID: " + id));

        tipoHerramientaMapper.updateEntityFromRequest(request, existente);
        HerramientaEntity actualizado = tipoHerramientaJpaRepository.save(existente);

        return tipoHerramientaMapper.toResponse(actualizado);
    }

    public void eliminarHerramienta(Integer id) {
        HerramientaEntity existente = tipoHerramientaJpaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tipo de herramienta no encontrado con ID: " + id));

        existente.setActivo(false);
        tipoHerramientaJpaRepository.save(existente);
    }
}
