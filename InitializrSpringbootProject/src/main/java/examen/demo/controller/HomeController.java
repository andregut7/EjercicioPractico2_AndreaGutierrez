package examen.demo.controller;

import examen.demo.domain.Usuario;
import examen.demo.domain.Rol;
import examen.demo.service.UsuarioService;
import examen.demo.service.RolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class HomeController {
    
    @Autowired
    private UsuarioService usuarioService;
    
    @Autowired
    private RolService rolService;
    
    @GetMapping("/")
    public String inicio(Model model, Authentication authentication) {
        if (authentication != null && authentication.isAuthenticated()) {
            String email = authentication.getName();
            Usuario usuario = usuarioService.findByEmail(email);
            
            if (usuario != null) {
                model.addAttribute("usuario", usuario);
            }
        }
        return "home";
    }
    
    @GetMapping("/home")
    public String home(Model model, Authentication authentication) {
        if (authentication != null && authentication.isAuthenticated()) {
            String email = authentication.getName();
            Usuario usuario = usuarioService.findByEmail(email);
            
            if (usuario != null) {
                model.addAttribute("usuario", usuario);
            }
        }
        return "home";
    }
    
    @GetMapping("/login")
    public String login() {
        return "login";
    }
    
    @GetMapping("/perfil")
    public String perfil(Model model, Authentication authentication) {
        if (authentication != null && authentication.isAuthenticated()) {
            String email = authentication.getName();
            Usuario usuario = usuarioService.findByEmail(email);
            
            if (usuario != null) {
                model.addAttribute("usuario", usuario);
            }
        }
        return "perfil";
    }
    
    @GetMapping("/reportes")
    public String reportes(Model model, Authentication authentication) {
        if (authentication != null && authentication.isAuthenticated()) {
            String email = authentication.getName();
            Usuario usuario = usuarioService.findByEmail(email);
            
            if (usuario != null) {
                model.addAttribute("usuario", usuario);
            }
            
            // Cargar datos para reportes
            List<Usuario> todosUsuarios = usuarioService.listarUsuarios();
            model.addAttribute("totalUsuarios", todosUsuarios.size());
            model.addAttribute("usuariosActivos", usuarioService.contarActivos());
            model.addAttribute("usuariosInactivos", usuarioService.contarInactivos());
            
            List<Rol> roles = rolService.listarRoles();
            model.addAttribute("totalRoles", roles.size());
            model.addAttribute("roles", roles);
            
            // Últimos 10 usuarios registrados (ordenados por fecha de creación)
            List<Usuario> ultimosUsuarios = usuarioService.listarOrdenadosPorFecha();
            if (ultimosUsuarios.size() > 10) {
                ultimosUsuarios = ultimosUsuarios.subList(ultimosUsuarios.size() - 10, ultimosUsuarios.size());
            }
            model.addAttribute("ultimosUsuarios", ultimosUsuarios);
        }
        return "reportes";
    }
    
    @GetMapping("/consultas")
    public String consultas(Model model, Authentication authentication,
                           @RequestParam(required = false) String busqueda,
                           @RequestParam(required = false) Long rolId,
                           @RequestParam(required = false) String tipo) {
        if (authentication != null && authentication.isAuthenticated()) {
            String email = authentication.getName();
            Usuario usuario = usuarioService.findByEmail(email);
            
            if (usuario != null) {
                model.addAttribute("usuario", usuario);
            }
            
            // Cargar roles para el filtro
            model.addAttribute("roles", rolService.listarRoles());
            
            // Realizar búsqueda según los parámetros
            List<Usuario> usuarios = null;
            
            if (busqueda != null && !busqueda.isEmpty()) {
                // Búsqueda por nombre o email
                usuarios = usuarioService.buscarPorNombreEmail(busqueda);
                model.addAttribute("busqueda", busqueda);
            } else if (rolId != null) {
                // Filtrar por rol
                Rol rol = rolService.obtenerPorId(rolId);
                if (rol != null) {
                    usuarios = usuarioService.buscarPorRol(rol);
                }
                model.addAttribute("rolId", rolId);
            } else if ("activos".equals(tipo)) {
                // Ver solo usuarios activos
                usuarios = usuarioService.listarUsuarios().stream()
                    .filter(u -> u.getActivo() != null && u.getActivo())
                    .collect(Collectors.toList());
            } else if ("inactivos".equals(tipo)) {
                // Ver solo usuarios inactivos
                usuarios = usuarioService.listarUsuarios().stream()
                    .filter(u -> u.getActivo() == null || !u.getActivo())
                    .collect(Collectors.toList());
            } else if ("recientes".equals(tipo)) {
                // Ver registros recientes
                List<Usuario> todos = usuarioService.listarOrdenadosPorFecha();
                if (todos.size() > 10) {
                    usuarios = todos.subList(todos.size() - 10, todos.size());
                } else {
                    usuarios = todos;
                }
            }
            
            model.addAttribute("usuarios", usuarios);
        }
        return "consultas";
    }
}