package cl.duocuc.pagoservice.controller;

import cl.duocuc.pagoservice.model.Pago;
import cl.duocuc.pagoservice.repository.PagoRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pagos")
@Tag(name = "Pagos", description = "Operaciones sobre comprobantes y pagos de compromisos")
public class PagoController {

    @Autowired
    private PagoRepository pagoRepository;

    @GetMapping
    @Operation(summary = "Listar todos los pagos")
    public List<Pago> listarPagos() {
        return pagoRepository.findAll();
    }

    @PostMapping
    @Operation(summary = "Registrar un pago")
    public ResponseEntity<Pago> crearPago(@RequestBody Pago pago) {
        Pago nuevo = pagoRepository.save(pago);
        return ResponseEntity.ok(nuevo);
    }

    @GetMapping("/compromiso/{compromisoId}")
    @Operation(summary = "Buscar pago por ID de compromiso")
    public ResponseEntity<Pago> obtenerPorCompromisoId(@PathVariable("compromisoId") Long compromisoId) {
        return pagoRepository.findByCompromisoId(compromisoId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
