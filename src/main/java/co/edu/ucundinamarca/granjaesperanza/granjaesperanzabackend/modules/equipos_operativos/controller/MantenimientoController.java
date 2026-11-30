package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.controller;

import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.dto.MantenimientoRequest;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.model.dto.MantenimientoResponse;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.equipos_operativos.service.MantenimientoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/mantenimientos")
@RequiredArgsConstructor
public class MantenimientoController {

    private final MantenimientoService mantenimientoService;

    @PostMapping
    public ResponseEntity<MantenimientoResponse> crearMantenimiento(@RequestBody @Valid MantenimientoRequest request) {
        MantenimientoResponse response = mantenimientoService.crearMantenimiento(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MantenimientoResponse> consultarMantenimiento(@PathVariable Integer id) {
        MantenimientoResponse response = mantenimientoService.consultarMantenimiento(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<MantenimientoResponse>> listarOFiltrarMantenimientos(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaInicio,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin) {

        if (fecha != null) {
            return ResponseEntity.ok(mantenimientoService.listarPorFecha(fecha));
        }

        if (fechaInicio != null && fechaFin != null) {
            return ResponseEntity.ok(mantenimientoService.listarPorRangoFechas(fechaInicio, fechaFin));
        }
        return ResponseEntity.ok(mantenimientoService.obtenerTodosLosMantenimientos());
    }

    @PutMapping("/{id}")
    public ResponseEntity<MantenimientoResponse> actualizarMantenimiento(
            @PathVariable Integer id,
            @RequestBody @Valid MantenimientoRequest request) {
        MantenimientoResponse response = mantenimientoService.actualizarMantenimiento(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarMantenimiento(@PathVariable Integer id) {
        mantenimientoService.eliminarMantenimiento(id);
        return ResponseEntity.noContent().build();
    }
}
