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

import cl.redpatrimonial.backend.dto.GuiaRequest;
import cl.redpatrimonial.backend.dto.GuiaResponse;
import cl.redpatrimonial.backend.service.GuiaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/guias")
@RequiredArgsConstructor
public class GuiaController {

    private final GuiaService guiaService;

    @GetMapping
    public ResponseEntity<List<GuiaResponse>> listar() {
        return ResponseEntity.ok(guiaService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GuiaResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(guiaService.buscarPorId(id));
    }

    @GetMapping("/codigo/{codigo}")
    public ResponseEntity<GuiaResponse> buscarPorCodigo(@PathVariable String codigo) {
        return ResponseEntity.ok(guiaService.buscarPorCodigo(codigo));
    }

    @PostMapping
    public ResponseEntity<GuiaResponse> crear(@Valid @RequestBody GuiaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(guiaService.crear(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GuiaResponse> actualizar(@PathVariable Long id, @Valid @RequestBody GuiaRequest request) {
        return ResponseEntity.ok(guiaService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        guiaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
