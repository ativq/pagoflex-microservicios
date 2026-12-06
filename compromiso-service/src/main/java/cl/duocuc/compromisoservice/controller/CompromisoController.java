package cl.duocuc.compromisoservice.controller;

import cl.duocuc.compromisoservice.model.Compromiso;
import cl.duocuc.compromisoservice.repository.CompromisoRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/compromisos")
@Tag(name = "Compromisos", description = "Operaciones sobre cuotas y compromisos de pago")
public class CompromisoController {

    @Autowired
    private CompromisoRepository compromisoRepository;

    @GetMapping
    @Operation(summary = "Listar todos los compromisos")
    public List<Compromiso> listarCompromisos() {
        return compromisoRepository.findAll();
    }

    @PostMapping
    @Operation(summary = "Registrar un nuevo compromiso")
    public ResponseEntity<Compromiso> crearCompromiso(@RequestBody Compromiso compromiso) {
        Compromiso nuevo = compromisoRepository.save(compromiso);
        return ResponseEntity.ok(nuevo);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un compromiso por ID")
    public ResponseEntity<Compromiso> actualizarCompromiso(@PathVariable("id") Long id, @RequestBody Compromiso compromiso) {
        return compromisoRepository.findById(id)
                .map(existente -> {
                    if (compromiso.getEstado() != null) existente.setEstado(compromiso.getEstado());
                    if (compromiso.getConcepto() != null) existente.setConcepto(compromiso.getConcepto());
                    if (compromiso.getMonto() != null) existente.setMonto(compromiso.getMonto());
                    Compromiso actualizado = compromisoRepository.save(existente);
                    return ResponseEntity.ok(actualizado);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/folio/{folio}/estado/{estado}")
    @Operation(summary = "Actualizar estado de compromiso directamente por Folio")
    public ResponseEntity<Compromiso> actualizarEstadoPorFolio(@PathVariable("folio") String folio, @PathVariable("estado") String estado) {
        return compromisoRepository.findAll().stream()
                .filter(c -> folio.equalsIgnoreCase(c.getFolio()))
                .findFirst()
                .map(existente -> {
                    existente.setEstado(estado);
                    Compromiso actualizado = compromisoRepository.save(existente);
                    return ResponseEntity.ok(actualizado);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/usuario/{usuarioId}")
    @Operation(summary = "Obtener compromisos por ID de usuario")
    public List<Compromiso> listarPorUsuario(@PathVariable("usuarioId") Long usuarioId) {
        return compromisoRepository.findByUsuarioId(usuarioId);
    }
}
