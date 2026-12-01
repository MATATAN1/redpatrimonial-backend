package cl.redpatrimonial.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import cl.redpatrimonial.backend.dto.EstadoLugarRequest;
import cl.redpatrimonial.backend.dto.EventoResponse;
import cl.redpatrimonial.backend.dto.LugarRequest;
import cl.redpatrimonial.backend.dto.LugarResponse;
import cl.redpatrimonial.backend.service.EventoService;
import cl.redpatrimonial.backend.service.LugarService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/lugares")
@RequiredArgsConstructor
public class LugarController {

    private final LugarService lugarService;
    private final EventoService eventoService;

    @GetMapping
    public ResponseEntity<List<LugarResponse>> listar(@RequestParam(required = false) String buscar) {
        return ResponseEntity.ok(lugarService.listar(buscar));
    }

    @GetMapping("/{id}")
    public ResponseEntity<LugarResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(lugarService.buscarPorId(id));
    }

    @GetMapping("/{id}/eventos")
    public ResponseEntity<List<EventoResponse>> eventosDelLugar(@PathVariable Long id) {
        return ResponseEntity.ok(eventoService.listarPorLugar(id));
    }

    @PostMapping
    public ResponseEntity<LugarResponse> crear(@Valid @RequestBody LugarRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(lugarService.crear(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LugarResponse> actualizar(@PathVariable Long id, @Valid @RequestBody LugarRequest request) {
        return ResponseEntity.ok(lugarService.actualizar(id, request));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<LugarResponse> cambiarEstado(@PathVariable Long id, @Valid @RequestBody EstadoLugarRequest request) {
        return ResponseEntity.ok(lugarService.cambiarEstado(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        lugarService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
