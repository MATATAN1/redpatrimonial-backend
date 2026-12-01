package cl.redpatrimonial.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.redpatrimonial.backend.dto.GuiaVoluntarioRequest;
import cl.redpatrimonial.backend.dto.GuiaVoluntarioResponse;
import cl.redpatrimonial.backend.service.GuiaVoluntarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/voluntarios")
@RequiredArgsConstructor
public class GuiaVoluntarioController {

    private final GuiaVoluntarioService guiaVoluntarioService;

    @GetMapping
    public ResponseEntity<List<GuiaVoluntarioResponse>> listar() {
        return ResponseEntity.ok(guiaVoluntarioService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GuiaVoluntarioResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(guiaVoluntarioService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<GuiaVoluntarioResponse> crear(@Valid @RequestBody GuiaVoluntarioRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(guiaVoluntarioService.crear(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GuiaVoluntarioResponse> actualizar(@PathVariable Long id, @Valid @RequestBody GuiaVoluntarioRequest request) {
        return ResponseEntity.ok(guiaVoluntarioService.actualizar(id, request));
    }

    @PostMapping("/{id}/asignar/{solicitudId}")
    public ResponseEntity<GuiaVoluntarioResponse> asignar(@PathVariable Long id, @PathVariable Long solicitudId) {
        return ResponseEntity.ok(guiaVoluntarioService.asignar(id, solicitudId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        guiaVoluntarioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
