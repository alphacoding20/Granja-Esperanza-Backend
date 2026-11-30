package co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.controller;

import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.dto.HerramientaRequest;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.model.dto.HerramientaResponse;
import co.edu.ucundinamarca.granjaesperanza.granjaesperanzabackend.modules.prestamo_herramientas.service.HerramientaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/herramientas")
@RequiredArgsConstructor
public class HerramientaController {

    private final HerramientaService tipoHerramientaService;

    @PostMapping
    public ResponseEntity<HerramientaResponse> crearHerramienta(@RequestBody @Valid HerramientaRequest request) {
        HerramientaResponse response = tipoHerramientaService.crearHerramienta(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<HerramientaResponse> consultarHerramienta(@PathVariable Integer id) {
        HerramientaResponse response = tipoHerramientaService.consultarHerramienta(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<HerramientaResponse>> obtenerTodasLasHerramientas() {
        List<HerramientaResponse> response = tipoHerramientaService.obtenerTodasLasHerramientas();
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<HerramientaResponse> actualizarHerramienta(
            @PathVariable Integer id,
            @RequestBody @Valid HerramientaRequest request) {
        HerramientaResponse response = tipoHerramientaService.actualizarHerramienta(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarHerramienta(@PathVariable Integer id) {
        tipoHerramientaService.eliminarHerramienta(id);
        return ResponseEntity.noContent().build();
    }
}