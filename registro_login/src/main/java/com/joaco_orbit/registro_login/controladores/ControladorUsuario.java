package com.joaco_orbit.registro_login.controladores;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.joaco_orbit.registro_login.modelos.LoginUsuario;
import com.joaco_orbit.registro_login.modelos.Usuario;
import com.joaco_orbit.registro_login.servicios.ServicioUsuarios;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class ControladorUsuario {

    @Autowired
    private final ServicioUsuarios servicioUsuarios;

    public ControladorUsuario (ServicioUsuarios servicioUsuarios){
        this.servicioUsuarios = servicioUsuarios;
    }

    @GetMapping("/")
    public String loginRegistro (@ModelAttribute("usuarioLogin") LoginUsuario login, @ModelAttribute("nuevoUsuario") Usuario usuario){
        
        return "index";
    }

    @GetMapping("/inicio")
    public String inicio (HttpSession sesion){
        if (sesion.getAttribute("usuarioActual") == null) {
            return "redirect:/";
        }
        return "inicio";
    }

    @PostMapping("/procesa/registro")
    public String procesaRegistro(  @Valid @ModelAttribute("nuevoUsuario") Usuario usuario, 
                                    BindingResult validaciones,
                                    HttpSession sesion,
                                    Model modelo){
        if (validaciones.hasErrors()){
            modelo.addAttribute("usuarioLogin", new LoginUsuario());
            return "index";
        }
        if (this.servicioUsuarios.obtenerPorNombreUsuario(usuario.getNombreUsuario()) != null){
            validaciones.rejectValue("nombreUsuario", "usuarioOcupado", "Elije otro nombre de usuario");
            modelo.addAttribute("usuarioLogin", new LoginUsuario());
            return "index";
        };

        if (! usuario.getPassword().equals(usuario.getConfirmPassword())){
            validaciones.rejectValue("password", "passwordNoCoincide", "Las contraseñas no coinciden");
            modelo.addAttribute("usuarioLogin", new LoginUsuario());
            return "index";
        }

        usuario = this.servicioUsuarios.guardarUsuario(usuario);
        sesion.setAttribute("usuarioActual", usuario);
        return "redirect:/inicio";
    }

    @PostMapping("/procesa/login")
    public String procesaLogin( @Valid @ModelAttribute("usuarioLogin") LoginUsuario login,
                                BindingResult validaciones,
                                HttpSession sesion,
                                Model modelo){
        if (validaciones.hasErrors()){
            modelo.addAttribute("nuevoUsuario", new Usuario());
            return "index";
        }
        if (this.servicioUsuarios.obtenerPorNombreUsuario(login.getNombreUsuario()) == null){
            validaciones.rejectValue("nombreUsuario", "usuarioIncorrecto", "Ese nombre de usuario no existe");
            modelo.addAttribute("nuevoUsuario", new Usuario());
            return "index";
        }

        if (!BCrypt.checkpw(login.getPassword(), this.servicioUsuarios.obtenerPorNombreUsuario(login.getNombreUsuario()).getPassword())){
            validaciones.rejectValue("password", "contraseñaIncorrecta", "La contraseña es incorrecta");
            modelo.addAttribute("nuevoUsuario", new Usuario());
            return "index";
        }

        sesion.setAttribute("usuarioActual", this.servicioUsuarios.obtenerPorNombreUsuario(login.getNombreUsuario()));
        return "redirect:/inicio";
    }
}