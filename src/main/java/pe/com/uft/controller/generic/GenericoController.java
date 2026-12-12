package pe.com.uft.controller.generic;

import org.springframework.data.domain.Page;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import pe.com.uft.service.generic.GenericoService;

public abstract class GenericoController<T> {

    // importamos el servicio generico
    protected abstract GenericoService<T> getServicio();

    // configuracion de rutas y vistas
    protected abstract String getRuta();
    protected abstract String getVistaListar();
    protected abstract String getVistaRegistrar();
    protected abstract String getVistaActualizar();
    protected abstract String getVistaHabilitar();

    // nombres de atributos del Thymeleaf
    protected abstract String getNombreLista();
    protected abstract String getNombreObjeto();

    // crear el objeto
    protected abstract T crearObjeto();

    // cantidad de registros por paginas
    protected int getCantidad() {
        return 10;
    }

    // cargar los combos
    protected void cargarCombos(Model modelo) {
        // solo se sobreescribe si el formulario tiene combos
    }

    // datos de la paginacion
    protected void cargarPaginacion(Model modelo, Page<T> resultado) {
        modelo.addAttribute("paginaactual", resultado.getNumber());
        modelo.addAttribute("totalpaginas", resultado.getTotalPages());
        modelo.addAttribute("totalregistros", resultado.getTotalElements());
    }

    @GetMapping("/listar")
    public String listar(Model modelo,
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int cantidad) {

        pagina = Math.max(pagina, 0);
        cantidad = Math.max(1, Math.min(cantidad, 100));

        Page<T> resultado = getServicio().findCustomPage(pagina, cantidad);

        modelo.addAttribute(getNombreLista(), resultado.getContent());
        cargarPaginacion(modelo, resultado);

        return getVistaListar();
    }

    @GetMapping("/listartodo")
    public String listartodo(Model modelo,
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int cantidad) {

        pagina = Math.max(pagina, 0);
        cantidad = Math.max(1, Math.min(cantidad, 100));

        Page<T> resultado = getServicio().findPage(pagina, cantidad);

        modelo.addAttribute(getNombreLista(), resultado.getContent());
        cargarPaginacion(modelo, resultado);

        return getVistaListar();
    }

    @GetMapping("/registro")
    public String registro(Model modelo) {
        modelo.addAttribute(getNombreObjeto(), crearObjeto());
        cargarCombos(modelo);
        return getVistaRegistrar();
    }

    @GetMapping("/actualiza/{id}")
    public String actualizarVista(@PathVariable Long id, Model modelo) {
        modelo.addAttribute(getNombreObjeto(), getServicio().findById(id));
        cargarCombos(modelo);
        return getVistaActualizar();
    }

    @GetMapping("/habilita")
    public String habilitarVista(Model modelo,
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int cantidad) {

        pagina = Math.max(pagina, 0);
        cantidad = Math.max(1, Math.min(cantidad, 100));

        Page<T> resultado = getServicio().findPage(pagina, cantidad);

        modelo.addAttribute(getNombreLista(), resultado.getContent());
        cargarPaginacion(modelo, resultado);

        return getVistaHabilitar();
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        getServicio().delete(id);
        return "redirect:/" + getRuta() + "/listar";
    }

    @GetMapping("/habilitar/{id}")
    public String habilitar(@PathVariable Long id) {
        getServicio().enable(id);
        return "redirect:/" + getRuta() + "/habilita";
    }

    @GetMapping("/deshabilitar/{id}")
    public String deshabilitar(@PathVariable Long id) {
        getServicio().delete(id);
        return "redirect:/" + getRuta() + "/habilita";
    }

    @PostMapping("/registrar")
    public String registrar(@ModelAttribute T obj) {
        getServicio().add(obj);
        return "redirect:/" + getRuta() + "/listar";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizar(@ModelAttribute T obj, @PathVariable Long id) {
        getServicio().update(obj, id);
        return "redirect:/" + getRuta() + "/listar";
    }

}
