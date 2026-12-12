package pe.com.uft.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import pe.com.uft.controller.generic.GenericoController;
import pe.com.uft.dto.TipocomprobanteDTO;
import pe.com.uft.service.TipocomprobanteService;
import pe.com.uft.service.generic.GenericoService;

@Controller
@RequestMapping("/tipocomprobante")
public class TipocomprobanteController extends GenericoController<TipocomprobanteDTO> {

    // Inyección de dependencia
    private final TipocomprobanteService servicio;

    public TipocomprobanteController(TipocomprobanteService servicio) {
        this.servicio = servicio;
    }

    // Servicio genérico
    @Override
    protected GenericoService<TipocomprobanteDTO> getServicio() {
        return servicio;
    }

    // Ruta principal
    @Override
    protected String getRuta() {
        return "tipocomprobante";
    }

    // Vista listar
    @Override
    protected String getVistaListar() {
        return "tipocomprobante/listartipocomprobante";
    }

    // Vista registrar
    @Override
    protected String getVistaRegistrar() {
        return "tipocomprobante/registrartipocomprobante";
    }

    // Vista actualizar
    @Override
    protected String getVistaActualizar() {
        return "tipocomprobante/actualizartipocomprobante";
    }

    // Vista habilitar
    @Override
    protected String getVistaHabilitar() {
        return "tipocomprobante/habilitartipocomprobante";
    }

    // Nombre de la lista para Thymeleaf
    @Override
    protected String getNombreLista() {
        return "listatipocomprobante";
    }

    // Nombre del objeto para Thymeleaf
    @Override
    protected String getNombreObjeto() {
        return "tipocomprobante";
    }

    // Crear objeto
    @Override
    protected TipocomprobanteDTO crearObjeto() {
        return new TipocomprobanteDTO();
    }

    // Registrar tipo de comprobante
    @Override
    @PostMapping("/registrar")
    public String registrar(@ModelAttribute("tipocomprobante") TipocomprobanteDTO obj) {
        servicio.add(obj);
        return "redirect:/tipocomprobante/listar";
    }

    // Actualizar tipo de comprobante
    @Override
    @PostMapping("/actualizar/{id}")
    public String actualizar(@ModelAttribute("tipocomprobante") TipocomprobanteDTO obj,
            @PathVariable Long id) {
        servicio.update(obj, id);
        return "redirect:/tipocomprobante/listar";
    }

}