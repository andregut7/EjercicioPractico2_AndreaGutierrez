package examen.demo.repository;

import examen.demo.domain.Usuario;
import examen.demo.domain.Rol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;  // <- IMPORTAR

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Método que necesitamos para login
    Optional<Usuario> findByEmail(String email);


    // Métodos que ya tenías
    List<Usuario> findByRol(Rol rol);

    List<Usuario> findByFechaCreacionBetween(LocalDateTime start, LocalDateTime end);

    List<Usuario> findByNombreContainingOrEmailContaining(String nombre, String email);

    @Query("SELECT COUNT(u) FROM Usuario u WHERE u.activo = true")
    Long countActivos();

    @Query("SELECT COUNT(u) FROM Usuario u WHERE u.activo = false")
    Long countInactivos();

    List<Usuario> findAllByOrderByFechaCreacionAsc();
    
    
}
