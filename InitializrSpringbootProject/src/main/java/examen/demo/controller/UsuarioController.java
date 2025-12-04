package examen.demo.controller;

import examen.demo.domain.Usuario;
import examen.demo.domain.Rol;
import examen.demo.service.UsuarioService;
import examen.demo.service.RolService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final RolService rolService;

    public UsuarioController(UsuarioService usuarioService, RolService rolService) {
        this.usuarioService = usuarioService;
        this.rolService = rolService;
    }

    @GetMapping
    public String listarUsuarios(Model model) {
        List<Usuario> usuarios = usuarioService.listarUsuarios();
        model.addAttribute("usuarios", usuarios);
        return "usuario/listar";
    }

    @GetMapping("/crear")
    public String crearUsuarioForm(Model model) {
        model.addAttribute("usuario", new Usuario());
        model.addAttribute("roles", rolService.listarRoles());
        return "usuario/crear";
    }

    @PostMapping("/crear")
    public String guardarUsuario(@ModelAttribute Usuario usuario) {
        usuarioService.guardar(usuario);
        return "redirect:/usuarios";
    }

    @GetMapping("/editar/{id}")
    public String editarUsuarioForm(@PathVariable Long id, Model model) {
        Usuario usuario = usuarioService.obtenerPorId(id);
        model.addAttribute("usuario", usuario);
        model.addAttribute("roles", rolService.listarRoles());
        return "usuario/editar";
    }

 @PostMapping("/editar")
public String actualizarUsuario(@ModelAttribute Usuario usuario) {
    // Cargar el usuario existente para mantener datos no editados
    Usuario usuarioExistente = usuarioService.obtenerPorId(usuario.getId());
    
    usuarioExistente.setNombre(usuario.getNombre());
    usuarioExistente.setApellido(usuario.getApellido());
    usuarioExistente.setEmail(usuario.getEmail());
    
    // Solo actualizar password si se proporciona uno nuevo
    if (usuario.getPassword() != null && !usuario.getPassword().isEmpty()) {
        usuarioExistente.setPassword(usuario.getPassword());
    }
    
    // Buscar y asignar el rol
    Rol rol = rolService.obtenerPorId(usuario.getRol().getId());
    usuarioExistente.setRol(rol);
    
    usuarioService.guardar(usuarioExistente);
    return "redirect:/usuarios";
}

    @GetMapping("/eliminar/{id}")
    public String eliminarUsuario(@PathVariable Long id) {
        usuarioService.eliminar(id);
        return "redirect:/usuarios";
    }

    @GetMapping("/detalle/{id}")
    public String detalleUsuario(@PathVariable Long id, Model model) {
        Usuario usuario = usuarioService.obtenerPorId(id);
        model.addAttribute("usuario", usuario);
        return "usuario/detalle";
    }
}
