package cl.duocuc.pagoservice.repository;

import cl.duocuc.pagoservice.model.Pago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PagoRepository extends JpaRepository<Pago, Long> {
    Optional<Pago> findByNumeroComprobante(String numeroComprobante);
    Optional<Pago> findByCompromisoId(Long compromisoId);
}
