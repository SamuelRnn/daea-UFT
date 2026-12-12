package pe.com.uft.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import pe.com.uft.controller.generic.GenericoController;
import pe.com.uft.dto.TipodocumentoDTO;
import pe.com.uft.service.TipodocumentoService;
import pe.com.uft.service.generic.GenericoService;

@Controller
@RequestMapping("/tipodocumento")
public class TipodocumentoController extends GenericoController<TipodocumentoDTO> {

    // Inyección de dependencia
    private final TipodocumentoService servicio;

    public TipodocumentoController(TipodocumentoService servicio) {
        this.servicio = servicio;
    }

    // Servicio genérico
    @Override
    protected GenericoService<TipodocumentoDTO> getServicio() {
        return servicio;
    }

    // Ruta principal
    @Override
    protected String getRuta() {
        return "tipodocumento";
    }

    // Vista listar
    @Override
    protected String getVistaListar() {
        return "tipodocumento/listartipodocumento";
    }

    // Vista registrar
    @Override
    protected String getVistaRegistrar() {
        return "tipodocumento/registrartipodocumento";
    }

    // Vista actualizar
    @Override
    protected String getVistaActualizar() {
        return "tipodocumento/actualizartipodocumento";
    }

    // Vista habilitar
    @Override
    protected String getVistaHabilitar() {
        return "tipodocumento/habilitartipodocumento";
    }

    // Nombre de la lista para Thymeleaf
    @Override
    protected String getNombreLista() {
        return "listatipodocumento";
    }

    // Nombre del objeto para Thymeleaf
    @Override
    protected String getNombreObjeto() {
        return "tipodocumento";
    }

    // Crear objeto
    @Override
    protected TipodocumentoDTO crearObjeto() {
        return new TipodocumentoDTO();
    }

    // Registrar tipo de documento
    @Override
    @PostMapping("/registrar")
    public String registrar(@ModelAttribute("tipodocumento") TipodocumentoDTO obj) {
        servicio.add(obj);
        return "redirect:/tipodocumento/listar";
    }

    // Actualizar tipo de documento
    @Override
    @PostMapping("/actualizar/{id}")
    public String actualizar(@ModelAttribute("tipodocumento") TipodocumentoDTO obj,
            @PathVariable Long id) {
        servicio.update(obj, id);
        return "redirect:/tipodocumento/listar";
    }

}
