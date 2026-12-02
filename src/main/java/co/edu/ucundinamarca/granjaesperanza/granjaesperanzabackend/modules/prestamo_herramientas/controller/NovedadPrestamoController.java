package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.controller;

import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.dto.NovedadPrestamoResponse;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.service.NovedadPrestamoService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/novedades-prestamo")
@RequiredArgsConstructor
public class NovedadPrestamoController {

    private final NovedadPrestamoService novedadPrestamoService;

    @GetMapping("/{id}")
    public ResponseEntity<NovedadPrestamoResponse> consultarNovedadPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(novedadPrestamoService.consultarNovedadPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<NovedadPrestamoResponse>> listarNovedades(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaInicio,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin,
            @RequestParam(required = false) Integer idPrestamo,
            @RequestParam(required = false) String cedula
    ) {
        return ResponseEntity.ok(
                novedadPrestamoService.listarNovedades(fecha, fechaInicio, fechaFin, idPrestamo, cedula)
        );
    }
}
