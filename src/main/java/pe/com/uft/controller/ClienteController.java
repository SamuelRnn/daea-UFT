package pe.com.uft.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import pe.com.uft.controller.generic.GenericoController;

import pe.com.uft.dto.ClienteDTO;
import pe.com.uft.dto.DistritoDTO;
import pe.com.uft.dto.TipodocumentoDTO;

import pe.com.uft.service.ClienteService;
import pe.com.uft.service.DistritoService;
import pe.com.uft.service.TipodocumentoService;

import pe.com.uft.service.generic.GenericoService;

@Controller
@RequestMapping("/cliente")
public class ClienteController extends GenericoController<ClienteDTO> {

    // Inyección de dependencias
    private final ClienteService servicio;
    private final DistritoService servicioDis;
    private final TipodocumentoService servicioTip;

    // Constructor
    public ClienteController(
            ClienteService servicio,
            DistritoService servicioDis,
            TipodocumentoService servicioTip) {

        this.servicio = servicio;
        this.servicioDis = servicioDis;
        this.servicioTip = servicioTip;
    }

    // Obtener servicio genérico
    @Override
    protected GenericoService<ClienteDTO> getServicio() {
        return servicio;
    }

    // Ruta principal
    @Override
    protected String getRuta() {
        return "cliente";
    }

    // Vista listar
    @Override
    protected String getVistaListar() {
        return "cliente/listarcliente";
    }

    // Vista registrar
    @Override
    protected String getVistaRegistrar() {
        return "cliente/registrarcliente";
    }

    // Vista actualizar
    @Override
    protected String getVistaActualizar() {
        return "cliente/actualizarcliente";
    }

    // Vista habilitar
    @Override
    protected String getVistaHabilitar() {
        return "cliente/habilitarcliente";
    }

    // Nombre de la lista para Thymeleaf
    @Override
    protected String getNombreLista() {
        return "listacliente";
    }

    // Nombre del objeto para Thymeleaf
    @Override
    protected String getNombreObjeto() {
        return "cliente";
    }

    // Crear objeto Cliente
    @Override
    protected ClienteDTO crearObjeto() {
        ClienteDTO cliente = new ClienteDTO();

        cliente.setDistrito(new DistritoDTO());

        TipodocumentoDTO tipodocumento = new TipodocumentoDTO();
        tipodocumento.setCodigo(null);
        cliente.setTipodocumento(tipodocumento);

        return cliente;
    }

    // Cargar ComboBox de Distrito y Tipo de Documento
    @Override
    protected void cargarCombos(Model modelo) {
        modelo.addAttribute(
                "listadistrito",
                servicioDis.findAllCustom());

        modelo.addAttribute(
                "listatipodocumento",
                servicioTip.findAllCustom());
    }

    // Registrar cliente
    @Override
    @PostMapping("/registrar")
    public String registrar(
            @ModelAttribute("cliente") ClienteDTO obj) {

        servicio.add(obj);
        return "redirect:/cliente/listar";
    }

    // Actualizar cliente
    @Override
    @PostMapping("/actualizar/{id}")
    public String actualizar(
            @ModelAttribute("cliente") ClienteDTO obj,
            @PathVariable Long id) {

        servicio.update(obj, id);
        return "redirect:/cliente/listar";
    }

}
