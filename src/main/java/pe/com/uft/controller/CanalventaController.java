package pe.com.uft.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import pe.com.uft.controller.generic.GenericoController;
import pe.com.uft.dto.CanalventaDTO;
import pe.com.uft.service.CanalventaService;
import pe.com.uft.service.generic.GenericoService;

@Controller
@RequestMapping("/canalventa")
public class CanalventaController extends GenericoController<CanalventaDTO> {

    // Inyección de dependencia
    private final CanalventaService servicio;

    public CanalventaController(CanalventaService servicio) {
        this.servicio = servicio;
    }

    // Servicio genérico
    @Override
    protected GenericoService<CanalventaDTO> getServicio() {
        return servicio;
    }

    // Ruta principal
    @Override
    protected String getRuta() {
        return "canalventa";
    }

    // Vista listar
    @Override
    protected String getVistaListar() {
        return "canalventa/listarcanalventa";
    }

    // Vista registrar
    @Override
    protected String getVistaRegistrar() {
        return "canalventa/registrarcanalventa";
    }

    // Vista actualizar
    @Override
    protected String getVistaActualizar() {
        return "canalventa/actualizarcanalventa";
    }

    // Vista habilitar
    @Override
    protected String getVistaHabilitar() {
        return "canalventa/habilitarcanalventa";
    }

    // Nombre de la lista para Thymeleaf
    @Override
    protected String getNombreLista() {
        return "listacanalventa";
    }

    // Nombre del objeto para Thymeleaf
    @Override
    protected String getNombreObjeto() {
        return "canalventa";
    }

    // Crear objeto
    @Override
    protected CanalventaDTO crearObjeto() {
        return new CanalventaDTO();
    }

    // Registrar canal de venta
    @Override
    @PostMapping("/registrar")
    public String registrar(@ModelAttribute("canalventa") CanalventaDTO obj) {
        servicio.add(obj);
        return "redirect:/canalventa/listar";
    }

    // Actualizar canal de venta
    @Override
    @PostMapping("/actualizar/{id}")
    public String actualizar(@ModelAttribute("canalventa") CanalventaDTO obj,
            @PathVariable Long id) {
        servicio.update(obj, id);
        return "redirect:/canalventa/listar";
    }

}
