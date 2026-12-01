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

import cl.redpatrimonial.backend.dto.AvisoRequest;
import cl.redpatrimonial.backend.dto.AvisoResponse;
import cl.redpatrimonial.backend.service.AvisoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/avisos")
@RequiredArgsConstructor
public class AvisoController {

    private final AvisoService avisoService;

    @GetMapping
    public ResponseEntity<List<AvisoResponse>> listar() {
        return ResponseEntity.ok(avisoService.listar());
    }

    @PostMapping
    public ResponseEntity<AvisoResponse> crear(@Valid @RequestBody AvisoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(avisoService.crear(request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        avisoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
