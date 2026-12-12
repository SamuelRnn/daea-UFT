package pe.com.uft.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import pe.com.uft.controller.generic.GenericoController;
import pe.com.uft.dto.MarcaDTO;
import pe.com.uft.service.MarcaService;
import pe.com.uft.service.generic.GenericoService;

@Controller
@RequestMapping("/marca")
public class MarcaController extends GenericoController<MarcaDTO> {

    // Inyección de dependencia
    private final MarcaService servicio;

    public MarcaController(MarcaService servicio) {
        this.servicio = servicio;
    }

    // Servicio genérico
    @Override
    protected GenericoService<MarcaDTO> getServicio() {
        return servicio;
    }

    // Ruta principal
    @Override
    protected String getRuta() {
        return "marca";
    }

    // Vista listar
    @Override
    protected String getVistaListar() {
        return "marca/listarmarca";
    }

    // Vista registrar
    @Override
    protected String getVistaRegistrar() {
        return "marca/registrarmarca";
    }

    // Vista actualizar
    @Override
    protected String getVistaActualizar() {
        return "marca/actualizarmarca";
    }

    // Vista habilitar
    @Override
    protected String getVistaHabilitar() {
        return "marca/habilitarmarca";
    }

    // Nombre de la lista para Thymeleaf
    @Override
    protected String getNombreLista() {
        return "listamarca";
    }

    // Nombre del objeto para Thymeleaf
    @Override
    protected String getNombreObjeto() {
        return "marca";
    }

    // Crear objeto
    @Override
    protected MarcaDTO crearObjeto() {
        return new MarcaDTO();
    }

    // Registrar marca
    @Override
    @PostMapping("/registrar")
    public String registrar(@ModelAttribute("marca") MarcaDTO obj) {
        servicio.add(obj);
        return "redirect:/marca/listar";
    }

    // Actualizar marca
    @Override
    @PostMapping("/actualizar/{id}")
    public String actualizar(@ModelAttribute("marca") MarcaDTO obj,
            @PathVariable Long id) {
        servicio.update(obj, id);
        return "redirect:/marca/listar";
    }

}
