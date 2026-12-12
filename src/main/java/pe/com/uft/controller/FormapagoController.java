package pe.com.uft.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import pe.com.uft.controller.generic.GenericoController;
import pe.com.uft.dto.FormapagoDTO;
import pe.com.uft.service.FormapagoService;
import pe.com.uft.service.generic.GenericoService;

@Controller
@RequestMapping("/formapago")
public class FormapagoController extends GenericoController<FormapagoDTO> {

    // Inyección de dependencia
    private final FormapagoService servicio;

    public FormapagoController(FormapagoService servicio) {
        this.servicio = servicio;
    }

    // Servicio genérico
    @Override
    protected GenericoService<FormapagoDTO> getServicio() {
        return servicio;
    }

    // Ruta principal
    @Override
    protected String getRuta() {
        return "formapago";
    }

    // Vista listar
    @Override
    protected String getVistaListar() {
        return "formapago/listarformapago";
    }

    // Vista registrar
    @Override
    protected String getVistaRegistrar() {
        return "formapago/registrarformapago";
    }

    // Vista actualizar
    @Override
    protected String getVistaActualizar() {
        return "formapago/actualizarformapago";
    }

    // Vista habilitar
    @Override
    protected String getVistaHabilitar() {
        return "formapago/habilitarformapago";
    }

    // Nombre de la lista para Thymeleaf
    @Override
    protected String getNombreLista() {
        return "listaformapago";
    }

    // Nombre del objeto para Thymeleaf
    @Override
    protected String getNombreObjeto() {
        return "formapago";
    }

    // Crear objeto
    @Override
    protected FormapagoDTO crearObjeto() {
        return new FormapagoDTO();
    }

    // Registrar forma de pago
    @Override
    @PostMapping("/registrar")
    public String registrar(@ModelAttribute("formapago") FormapagoDTO obj) {
        servicio.add(obj);
        return "redirect:/formapago/listar";
    }

    // Actualizar forma de pago
    @Override
    @PostMapping("/actualizar/{id}")
    public String actualizar(@ModelAttribute("formapago") FormapagoDTO obj,
            @PathVariable Long id) {
        servicio.update(obj, id);
        return "redirect:/formapago/listar";
    }

}
