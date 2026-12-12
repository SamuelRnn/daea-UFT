package pe.com.uft.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import pe.com.uft.controller.generic.GenericoController;
import pe.com.uft.dto.DistritoDTO;
import pe.com.uft.service.DistritoService;
import pe.com.uft.service.generic.GenericoService;

@Controller
@RequestMapping("/distrito")
public class DistritoController extends GenericoController<DistritoDTO> {

    // Inyección de dependencia
    private final DistritoService servicio;

    public DistritoController(DistritoService servicio) {
        this.servicio = servicio;
    }

    // Servicio genérico
    @Override
    protected GenericoService<DistritoDTO> getServicio() {
        return servicio;
    }

    // Ruta principal
    @Override
    protected String getRuta() {
        return "distrito";
    }

    // Vista listar
    @Override
    protected String getVistaListar() {
        return "distrito/listardistrito";
    }

    // Vista registrar
    @Override
    protected String getVistaRegistrar() {
        return "distrito/registrardistrito";
    }

    // Vista actualizar
    @Override
    protected String getVistaActualizar() {
        return "distrito/actualizardistrito";
    }

    // Vista habilitar
    @Override
    protected String getVistaHabilitar() {
        return "distrito/habilitardistrito";
    }

    // Nombre de la lista para Thymeleaf
    @Override
    protected String getNombreLista() {
        return "listadistrito";
    }

    // Nombre del objeto para Thymeleaf
    @Override
    protected String getNombreObjeto() {
        return "distrito";
    }

    // Crear objeto
    @Override
    protected DistritoDTO crearObjeto() {
        return new DistritoDTO();
    }

    // Registrar distrito
    @Override
    @PostMapping("/registrar")
    public String registrar(@ModelAttribute("distrito") DistritoDTO obj) {
        servicio.add(obj);
        return "redirect:/distrito/listar";
    }

    // Actualizar distrito
    @Override
    @PostMapping("/actualizar/{id}")
    public String actualizar(@ModelAttribute("distrito") DistritoDTO obj,
            @PathVariable Long id) {
        servicio.update(obj, id);
        return "redirect:/distrito/listar";
    }

}