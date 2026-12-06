package cl.duocuc.compromisoservice.repository;

import cl.duocuc.compromisoservice.model.Compromiso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CompromisoRepository extends JpaRepository<Compromiso, Long> {
    List<Compromiso> findByUsuarioId(Long usuarioId);
    List<Compromiso> findByEmpresaId(Long empresaId);
}
