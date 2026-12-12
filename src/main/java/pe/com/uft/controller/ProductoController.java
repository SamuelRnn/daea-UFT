package pe.com.uft.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import pe.com.uft.controller.generic.GenericoController;

import pe.com.uft.dto.ProductoDTO;
import pe.com.uft.dto.MarcaDTO;
import pe.com.uft.dto.CategoriaDTO;

import pe.com.uft.service.ProductoService;
import pe.com.uft.service.MarcaService;
import pe.com.uft.service.CategoriaService;

import pe.com.uft.service.generic.GenericoService;

@Controller
@RequestMapping("/producto")
public class ProductoController extends GenericoController<ProductoDTO> {

    // Inyección de dependencias
    private final ProductoService servicio;
    private final MarcaService servicioMar;
    private final CategoriaService servicioCat;

    // Constructor
    public ProductoController(
            ProductoService servicio,
            MarcaService servicioMar,
            CategoriaService servicioCat) {

        this.servicio = servicio;
        this.servicioMar = servicioMar;
        this.servicioCat = servicioCat;
    }

    // Obtener servicio genérico
    @Override
    protected GenericoService<ProductoDTO> getServicio() {
        return servicio;
    }

    // Ruta principal
    @Override
    protected String getRuta() {
        return "producto";
    }

    // Vista listar
    @Override
    protected String getVistaListar() {
        return "producto/listarproducto";
    }

    // Vista registrar
    @Override
    protected String getVistaRegistrar() {
        return "producto/registrarproducto";
    }

    // Vista actualizar
    @Override
    protected String getVistaActualizar() {
        return "producto/actualizarproducto";
    }

    // Vista habilitar
    @Override
    protected String getVistaHabilitar() {
        return "producto/habilitarproducto";
    }

    // Nombre de la lista para Thymeleaf
    @Override
    protected String getNombreLista() {
        return "listaproducto";
    }

    // Nombre del objeto para Thymeleaf
    @Override
    protected String getNombreObjeto() {
        return "producto";
    }

    // Crear objeto Producto
    @Override
    protected ProductoDTO crearObjeto() {
        ProductoDTO producto = new ProductoDTO();
        producto.setMarca(new MarcaDTO());
        producto.setCategoria(new CategoriaDTO());
        return producto;
    }

    // Cargar ComboBox de Marca y Categoría
    @Override
    protected void cargarCombos(Model modelo) {
        modelo.addAttribute(
                "listamarca",
                servicioMar.findAllCustom());

        modelo.addAttribute(
                "listacategoria",
                servicioCat.findAllCustom());
    }

    // Registrar producto
    @Override
    @PostMapping("/registrar")
    public String registrar(
            @ModelAttribute("producto") ProductoDTO obj) {

        servicio.add(obj);
        return "redirect:/producto/listar";
    }

    // Actualizar producto
    @Override
    @PostMapping("/actualizar/{id}")
    public String actualizar(
            @ModelAttribute("producto") ProductoDTO obj,
            @PathVariable Long id) {

        servicio.update(obj, id);
        return "redirect:/producto/listar";
    }

}
