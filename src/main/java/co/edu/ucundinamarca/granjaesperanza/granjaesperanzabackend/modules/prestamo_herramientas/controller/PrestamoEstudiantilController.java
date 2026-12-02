package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.controller;

import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.dto.DevolucionPrestamoRequest;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.dto.PrestamoEstudiantilRequest;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.dto.PrestamoEstudiantilResponse;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.service.PrestamoEstudiantilService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/prestamos-estudiantiles")
@RequiredArgsConstructor
public class PrestamoEstudiantilController {

    private final PrestamoEstudiantilService prestamoEstudiantilService;

    @PostMapping
    public ResponseEntity<PrestamoEstudiantilResponse> realizarPrestamoEstudiantil(@RequestBody @Valid PrestamoEstudiantilRequest request) {
        PrestamoEstudiantilResponse response = prestamoEstudiantilService.crearPrestamoEstudiantil(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/{id}/devolver")
    public ResponseEntity<PrestamoEstudiantilResponse> realizarDevolucion(
            @PathVariable Integer id,
            @RequestBody @Valid DevolucionPrestamoRequest request) {
        PrestamoEstudiantilResponse response = prestamoEstudiantilService.procesarDevolucion(id, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PrestamoEstudiantilResponse> consultarPrestamoEstudiantil(@PathVariable Integer id) {
        PrestamoEstudiantilResponse response = prestamoEstudiantilService.consultarPrestamoEstudiantil(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<PrestamoEstudiantilResponse>> obtenerTodosLosPrestamosEstudiantiles(
            @RequestParam(required = false) String cedula,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaInicio,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
            @RequestParam(required = false) Boolean soloActivos) {
        List<PrestamoEstudiantilResponse> response = prestamoEstudiantilService
                .obtenerTodosLosPrestamosEstudiantiles(cedula, fecha, fechaInicio, fechaFin, soloActivos);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPrestamoEstudiantil(@PathVariable Integer id) {
        prestamoEstudiantilService.eliminarPrestamoEstudiantil(id);
        return ResponseEntity.noContent().build();
    }
}
