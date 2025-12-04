package examen.demo.controller;

import examen.demo.domain.Rol;
import examen.demo.service.RolService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/roles")
public class RolController {

    private final RolService rolService;

    public RolController(RolService rolService) {
        this.rolService = rolService;
    }

    @GetMapping
    public String listarRoles(Model model) {
        List<Rol> roles = rolService.listarRoles();
        model.addAttribute("roles", roles);
        return "rol/listar";
    }

    @GetMapping("/crear")
    public String crearRolForm(Model model) {
        model.addAttribute("rol", new Rol());
        return "rol/crear";
    }

    @PostMapping("/crear")
    public String guardarRol(@ModelAttribute Rol rol) {
        rolService.guardar(rol);
        return "redirect:/roles";
    }

    @GetMapping("/editar/{id}")
    public String editarRolForm(@PathVariable Long id, Model model) {
        Rol rol = rolService.obtenerPorId(id);
        model.addAttribute("rol", rol);
        return "rol/editar";
    }

    @PostMapping("/editar")
    public String actualizarRol(@ModelAttribute Rol rol) {
        rolService.guardar(rol);
        return "redirect:/roles";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarRol(@PathVariable Long id) {
        rolService.eliminar(id);
        return "redirect:/roles";
    }
}
