package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.service;

import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.dto.HerramientaRequest;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.dto.HerramientaResponse;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.entity.HerramientaEntity;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.mapper.HerramientaMapper;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.repository.HerramientaJpaRepository;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.shared.exception.RecursoNoEncontradoException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HerramientaService {

    private final HerramientaJpaRepository herramientaJpaRepository;
    private final HerramientaMapper herramientaMapper;

    public HerramientaResponse crearHerramienta(HerramientaRequest request) {
        HerramientaEntity entity = herramientaMapper.toEntity(request);

        if (entity.getCantidad() == null || entity.getCantidad() < 0) {
            throw new IllegalArgumentException("La cantidad inicial no puede ser negativa");
        }

        entity.setDisponibles(entity.getCantidad());

        HerramientaEntity guardado = herramientaJpaRepository.save(entity);
        return herramientaMapper.toResponse(guardado);
    }

    public HerramientaResponse consultarHerramienta(Integer id) {
        HerramientaEntity entity = herramientaJpaRepository.findByIdAndActivoTrue(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Herramienta no encontrada con ID: " + id));
        return herramientaMapper.toResponse(entity);
    }

    public List<HerramientaResponse> buscarHerramientaPorNombre(String nombre) {
        String filtro = (nombre != null) ? nombre.trim() : "";
        return herramientaJpaRepository.findByNombreContainingIgnoreCaseAndActivoTrue(filtro).stream()
                .map(herramientaMapper::toResponse)
                .toList();
    }

    public List<HerramientaResponse> obtenerTodasLasHerramientas() {
        return herramientaJpaRepository.findAllByActivoTrue().stream()
                .map(herramientaMapper::toResponse)
                .toList();
    }

    @Transactional
    public HerramientaResponse actualizarHerramienta(Integer id, HerramientaRequest request) {
        HerramientaEntity existente = herramientaJpaRepository.findByIdAndActivoTrue(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Herramienta no encontrada con ID: " + id));

        int cantidadAnterior = existente.getCantidad();
        int disponiblesAnterior = existente.getDisponibles();
        int noDisponibles = cantidadAnterior - disponiblesAnterior;

        herramientaMapper.updateEntityFromRequest(request, existente);

        int nuevaCantidad = existente.getCantidad();
        if (nuevaCantidad < 0) {
            throw new RuntimeException("La cantidad total no puede ser negativa");
        }
        if (nuevaCantidad < noDisponibles) {
            throw new RuntimeException(
                    "No puedes reducir la cantidad a " + nuevaCantidad +
                            " porque hay " + noDisponibles + " unidades actualmente no disponibles"
            );
        }

        int delta = nuevaCantidad - cantidadAnterior;
        existente.setDisponibles(disponiblesAnterior + delta);

        HerramientaEntity actualizado = herramientaJpaRepository.save(existente);
        return herramientaMapper.toResponse(actualizado);
    }

    public void eliminarHerramienta(Integer id) {
        HerramientaEntity existente = herramientaJpaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Tipo de herramienta no encontrado con ID: " + id));

        existente.setActivo(false);
        herramientaJpaRepository.save(existente);
    }
}
