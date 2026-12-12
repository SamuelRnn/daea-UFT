package pe.com.uft.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import pe.com.uft.controller.generic.GenericoController;
import pe.com.uft.dto.ProveedorDTO;
import pe.com.uft.service.ProveedorService;
import pe.com.uft.service.generic.GenericoService;

@Controller
@RequestMapping("/proveedor")
public class ProveedorController extends GenericoController<ProveedorDTO> {

    // Inyección de dependencia
    private final ProveedorService servicio;

    public ProveedorController(ProveedorService servicio) {
        this.servicio = servicio;
    }

    // Servicio genérico
    @Override
    protected GenericoService<ProveedorDTO> getServicio() {
        return servicio;
    }

    // Ruta principal
    @Override
    protected String getRuta() {
        return "proveedor";
    }

    // Vista listar
    @Override
    protected String getVistaListar() {
        return "proveedor/listarproveedor";
    }

    // Vista registrar
    @Override
    protected String getVistaRegistrar() {
        return "proveedor/registrarproveedor";
    }

    // Vista actualizar
    @Override
    protected String getVistaActualizar() {
        return "proveedor/actualizarproveedor";
    }

    // Vista habilitar
    @Override
    protected String getVistaHabilitar() {
        return "proveedor/habilitarproveedor";
    }

    // Nombre de la lista para Thymeleaf
    @Override
    protected String getNombreLista() {
        return "listaproveedor";
    }

    // Nombre del objeto para Thymeleaf
    @Override
    protected String getNombreObjeto() {
        return "proveedor";
    }

    // Crear objeto
    @Override
    protected ProveedorDTO crearObjeto() {
        return new ProveedorDTO();
    }

    // Registrar proveedor
    @Override
    @PostMapping("/registrar")
    public String registrar(@ModelAttribute("proveedor") ProveedorDTO obj) {
        servicio.add(obj);
        return "redirect:/proveedor/listar";
    }

    // Actualizar proveedor
    @Override
    @PostMapping("/actualizar/{id}")
    public String actualizar(@ModelAttribute("proveedor") ProveedorDTO obj,
            @PathVariable Long id) {
        servicio.update(obj, id);
        return "redirect:/proveedor/listar";
    }

}
