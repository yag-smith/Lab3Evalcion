package com.saborgourmet.app.controllers;

import com.saborgourmet.app.entities.Usuario;
import com.saborgourmet.app.repositories.RolRepository;
import com.saborgourmet.app.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private RolRepository rolRepository;
    @GetMapping
    public String listarUsuarios(Model model) {
        model.addAttribute("titulo", "Gestión de Usuarios");
        model.addAttribute("listaUsuarios", usuarioService.listarTodos());
        return "admin/listar-usuarios"; // -> templates/admin/listar-usuarios.html
    }
    @GetMapping("/nuevo")
    public String formNuevoUsuario(Model model) {
        model.addAttribute("titulo", "Nuevo Usuario");
        model.addAttribute("usuario", new Usuario());
        model.addAttribute("listaRoles", rolRepository.findAll()); // Mandamos los roles
        return "admin/form-usuario"; // -> templates/admin/form-usuario.html
    }

    @GetMapping("/editar/{id}")
    public String formEditarUsuario(@PathVariable Long id, Model model) {
        Usuario usuario = usuarioService.obtenerPorId(id);
        if (usuario == null) {
            return "redirect:/admin/usuarios";
        }
        model.addAttribute("titulo", "Editar Usuario");
        model.addAttribute("usuario", usuario);
        model.addAttribute("listaRoles", rolRepository.findAll());
        return "admin/form-usuario";
    }
    @PostMapping("/guardar")
    public String guardarUsuario(@ModelAttribute Usuario usuario, RedirectAttributes flash) {
        // Llama al servicio que encripta la contraseña si es necesario
        usuarioService.guardar(usuario);
        flash.addFlashAttribute("success", "Usuario guardado con éxito.");
        return "redirect:/admin/usuarios";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarUsuario(@PathVariable Long id, RedirectAttributes flash) {
        usuarioService.eliminar(id);
        flash.addFlashAttribute("success", "Usuario eliminado con éxito.");
        return "redirect:/admin/usuarios";
    }
}