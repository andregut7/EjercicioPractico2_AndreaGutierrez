package examen.demo.service;

import examen.demo.domain.Usuario;
import examen.demo.domain.Rol;

import java.time.LocalDateTime;
import java.util.List;

public interface UsuarioService {
    List<Usuario> listarUsuarios();
    Usuario obtenerPorId(Long id);
    Usuario guardar(Usuario usuario);
    void eliminar(Long id);
    List<Usuario> buscarPorRol(Rol rol);
    List<Usuario> buscarPorFechas(LocalDateTime inicio, LocalDateTime fin);
    List<Usuario> buscarPorNombreEmail(String texto);
    Long contarActivos();
    Long contarInactivos();
    List<Usuario> listarOrdenadosPorFecha();
    Usuario findByEmail(String email); 
}
