package pe.com.uft.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import pe.com.uft.controller.generic.GenericoController;

import pe.com.uft.dto.EmpleadoDTO;
import pe.com.uft.dto.RolDTO;
import pe.com.uft.dto.TipodocumentoDTO;

import pe.com.uft.service.EmpleadoService;
import pe.com.uft.service.RolService;
import pe.com.uft.service.TipodocumentoService;

import pe.com.uft.service.generic.GenericoService;

@Controller
@RequestMapping("/empleado")
public class EmpleadoController extends GenericoController<EmpleadoDTO> {

    // Inyección de dependencias
    private final EmpleadoService servicio;
    private final RolService servicioRol;
    private final TipodocumentoService servicioTip;

    // Constructor
    public EmpleadoController(
            EmpleadoService servicio,
            RolService servicioRol,
            TipodocumentoService servicioTip) {

        this.servicio = servicio;
        this.servicioRol = servicioRol;
        this.servicioTip = servicioTip;
    }

    // Obtener servicio genérico
    @Override
    protected GenericoService<EmpleadoDTO> getServicio() {
        return servicio;
    }

    // Ruta principal
    @Override
    protected String getRuta() {
        return "empleado";
    }

    // Vista listar
    @Override
    protected String getVistaListar() {
        return "empleado/listarempleado";
    }

    // Vista registrar
    @Override
    protected String getVistaRegistrar() {
        return "empleado/registrarempleado";
    }

    // Vista actualizar
    @Override
    protected String getVistaActualizar() {
        return "empleado/actualizarempleado";
    }

    // Vista habilitar
    @Override
    protected String getVistaHabilitar() {
        return "empleado/habilitarempleado";
    }

    // Nombre de la lista para Thymeleaf
    @Override
    protected String getNombreLista() {
        return "listaempleado";
    }

    // Nombre del objeto para Thymeleaf
    @Override
    protected String getNombreObjeto() {
        return "empleado";
    }

    // Crear objeto Empleado
    @Override
    protected EmpleadoDTO crearObjeto() {
        EmpleadoDTO empleado = new EmpleadoDTO();
        empleado.setRol(new RolDTO());
        empleado.setTipodocumento(new TipodocumentoDTO());
        return empleado;
    }

    // Cargar ComboBox de Rol y Tipo de Documento
    @Override
    protected void cargarCombos(Model modelo) {
        modelo.addAttribute(
                "listarol",
                servicioRol.findAllCustom());

        modelo.addAttribute(
                "listatipodocumento",
                servicioTip.findAllCustom());
    }

    // Registrar empleado
    @Override
    @PostMapping("/registrar")
    public String registrar(
            @ModelAttribute("empleado") EmpleadoDTO obj) {

        servicio.add(obj);
        return "redirect:/empleado/listar";
    }

    // Actualizar empleado
    @Override
    @PostMapping("/actualizar/{id}")
    public String actualizar(
            @ModelAttribute("empleado") EmpleadoDTO obj,
            @PathVariable Long id) {

        servicio.update(obj, id);
        return "redirect:/empleado/listar";
    }

}
