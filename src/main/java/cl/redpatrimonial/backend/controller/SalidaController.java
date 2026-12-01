package cl.redpatrimonial.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.redpatrimonial.backend.dto.SalidaRequest;
import cl.redpatrimonial.backend.dto.SalidaResponse;
import cl.redpatrimonial.backend.service.SalidaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/salidas")
@RequiredArgsConstructor
public class SalidaController {

    private final SalidaService salidaService;

    @GetMapping
    public ResponseEntity<List<SalidaResponse>> listar() {
        return ResponseEntity.ok(salidaService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SalidaResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(salidaService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<SalidaResponse> crear(@Valid @RequestBody SalidaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(salidaService.crear(request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        salidaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
