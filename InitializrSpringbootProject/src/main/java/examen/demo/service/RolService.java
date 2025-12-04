package examen.demo.service;

import examen.demo.domain.Rol;

import java.util.List;

public interface RolService {
    List<Rol> listarRoles();
    Rol obtenerPorId(Long id);
    Rol guardar(Rol rol);
    void eliminar(Long id);
}
