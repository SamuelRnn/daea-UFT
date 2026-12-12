package pe.com.uft.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import pe.com.uft.controller.generic.GenericoController;
import pe.com.uft.dto.CategoriaDTO;
import pe.com.uft.service.CategoriaService;
import pe.com.uft.service.generic.GenericoService;

@Controller
@RequestMapping("/categoria")
public class CategoriaController extends GenericoController<CategoriaDTO> {

    // Inyección de dependencia
    private final CategoriaService servicio;

    public CategoriaController(CategoriaService servicio) {
        this.servicio = servicio;
    }

    // Servicio genérico
    @Override
    protected GenericoService<CategoriaDTO> getServicio() {
        return servicio;
    }

    // Ruta principal
    @Override
    protected String getRuta() {
        return "categoria";
    }

    // Vista listar
    @Override
    protected String getVistaListar() {
        return "categoria/listarcategoria";
    }

    // Vista registrar
    @Override
    protected String getVistaRegistrar() {
        return "categoria/registrarcategoria";
    }

    // Vista actualizar
    @Override
    protected String getVistaActualizar() {
        return "categoria/actualizarcategoria";
    }

    // Vista habilitar
    @Override
    protected String getVistaHabilitar() {
        return "categoria/habilitarcategoria";
    }

    // Nombre de la lista para Thymeleaf
    @Override
    protected String getNombreLista() {
        return "listacategoria";
    }

    // Nombre del objeto para Thymeleaf
    @Override
    protected String getNombreObjeto() {
        return "categoria";
    }

    // Crear objeto
    @Override
    protected CategoriaDTO crearObjeto() {
        return new CategoriaDTO();
    }

    // Registrar categoría
    @Override
    @PostMapping("/registrar")
    public String registrar(@ModelAttribute("categoria") CategoriaDTO obj) {
        servicio.add(obj);
        return "redirect:/categoria/listar";
    }

    // Actualizar categoría
    @Override
    @PostMapping("/actualizar/{id}")
    public String actualizar(@ModelAttribute("categoria") CategoriaDTO obj,
            @PathVariable Long id) {
        servicio.update(obj, id);
        return "redirect:/categoria/listar";
    }

}
