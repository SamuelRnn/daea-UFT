package pe.com.uft.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * Rutas que todavia no tienen logica de negocio (mock).
 * - Login: no valida credenciales, el boton de ingresar lleva directo al menu.
 * - Compras y ventas: solo muestran las vistas con datos de ejemplo.
 */
@Controller
public class InicioController {

    @GetMapping("/")
    public String raiz() {
        return "redirect:/index";
    }

    @GetMapping("/index")
    public String index() {
        return "index";
    }

    // Mock del login: cualquier envio del formulario entra al menu
    @PostMapping("/login")
    public String login() {
        return "redirect:/menuprincipal";
    }

    // Mock del logout
    @GetMapping("/logout")
    public String logout() {
        return "redirect:/index?logout";
    }

    @GetMapping("/menuprincipal")
    public String menuprincipal() {
        return "menuprincipal";
    }

    // Procesos de compras (mock)
    @GetMapping("/compra/listar")
    public String listarCompra() {
        return "compra/listarcompra";
    }

    @GetMapping("/compra/registro")
    public String registroCompra() {
        return "compra/registrarcompra";
    }

    @GetMapping("/compra/detalle")
    public String detalleCompra() {
        return "compra/detallecompra";
    }

    // Procesos de ventas (mock)
    @GetMapping("/venta/listar")
    public String listarVenta() {
        return "venta/listarventa";
    }

    @GetMapping("/venta/registro")
    public String registroVenta() {
        return "venta/registrarventa";
    }

    @GetMapping("/venta/detalle")
    public String detalleVenta() {
        return "venta/detalleventa";
    }
}
