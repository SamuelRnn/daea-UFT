package pe.com.uft.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import pe.com.uft.controller.generic.GenericoController;
import pe.com.uft.dto.RolDTO;
import pe.com.uft.service.RolService;
import pe.com.uft.service.generic.GenericoService;

@Controller
@RequestMapping("/rol")
public class RolController extends GenericoController<RolDTO> {

    // Inyección de dependencia
    private final RolService servicio;

    public RolController(RolService servicio) {
        this.servicio = servicio;
    }

    // Servicio genérico
    @Override
    protected GenericoService<RolDTO> getServicio() {
        return servicio;
    }

    // Ruta principal
    @Override
    protected String getRuta() {
        return "rol";
    }

    // Vista listar
    @Override
    protected String getVistaListar() {
        return "rol/listarrol";
    }

    // Vista registrar
    @Override
    protected String getVistaRegistrar() {
        return "rol/registrarrol";
    }

    // Vista actualizar
    @Override
    protected String getVistaActualizar() {
        return "rol/actualizarrol";
    }

    // Vista habilitar
    @Override
    protected String getVistaHabilitar() {
        return "rol/habilitarrol";
    }

    // Nombre de la lista para Thymeleaf
    @Override
    protected String getNombreLista() {
        return "listarol";
    }

    // Nombre del objeto para Thymeleaf
    @Override
    protected String getNombreObjeto() {
        return "rol";
    }

    // Crear objeto
    @Override
    protected RolDTO crearObjeto() {
        return new RolDTO();
    }

    // Registrar rol
    @Override
    @PostMapping("/registrar")
    public String registrar(@ModelAttribute("rol") RolDTO obj) {
        servicio.add(obj);
        return "redirect:/rol/listar";
    }

    // Actualizar rol
    @Override
    @PostMapping("/actualizar/{id}")
    public String actualizar(@ModelAttribute("rol") RolDTO obj,
            @PathVariable Long id) {
        servicio.update(obj, id);
        return "redirect:/rol/listar";
    }

}
