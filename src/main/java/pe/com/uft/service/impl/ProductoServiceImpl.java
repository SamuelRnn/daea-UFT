package pe.com.uft.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import pe.com.uft.dto.ProductoDTO;
import pe.com.uft.entity.CategoriaEntity;
import pe.com.uft.entity.MarcaEntity;
import pe.com.uft.entity.ProductoEntity;
import pe.com.uft.repository.ProductoRepository;
import pe.com.uft.service.ProductoService;

@Service
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository repositorio;
    private final ModelMapper modelMapper;

    public ProductoServiceImpl(ProductoRepository repositorio,
            ModelMapper modelMapper) {
        this.repositorio = repositorio;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<ProductoDTO> findAll() {
        List<ProductoEntity> lista = repositorio.findAll();
        return lista.stream()
                .map(c -> modelMapper.map(c, ProductoDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductoDTO> findAllCustom() {
        List<ProductoEntity> lista = repositorio.findAllCustom();
        return lista.stream()
                .map(c -> modelMapper.map(c, ProductoDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public ProductoDTO findById(Long id) {
        ProductoEntity lista = repositorio.findById(id).get();
        return modelMapper.map(lista, ProductoDTO.class);
    }

    @Override
    public ProductoDTO add(ProductoDTO obj) {

        ProductoEntity objpro = modelMapper.map(obj, ProductoEntity.class);

       
        objpro.setCodigo(null);
 

        // MarcaEntity
        MarcaEntity marca = new MarcaEntity();
        marca.setCodigo(obj.getMarca().getCodigo());
        objpro.setMarca(marca);

        // CategoriaEntity
        CategoriaEntity categoria = new CategoriaEntity();
        categoria.setCodigo(obj.getCategoria().getCodigo());
        objpro.setCategoria(categoria);

        return modelMapper.map(repositorio.save(objpro), ProductoDTO.class);
    }

    @Override
    public ProductoDTO update(ProductoDTO obj, Long id) {

        ProductoEntity objpro = repositorio.findById(id).get();

        modelMapper.map(obj, objpro);

      

        // MarcaEntity
        MarcaEntity marca = new MarcaEntity();
        marca.setCodigo(obj.getMarca().getCodigo());
        objpro.setMarca(marca);

        // CategoriaEntity
        CategoriaEntity categoria = new CategoriaEntity();
        categoria.setCodigo(obj.getCategoria().getCodigo());
        objpro.setCategoria(categoria);

        return modelMapper.map(repositorio.save(objpro), ProductoDTO.class);
    }

    @Override
    public ProductoDTO delete(Long id) {
        ProductoEntity objpro = repositorio.findById(id).get();
        objpro.setEstado(false);
        return modelMapper.map(repositorio.save(objpro), ProductoDTO.class);
    }

    @Override
    public ProductoDTO enable(Long id) {
        ProductoEntity objpro = repositorio.findById(id).get();
        objpro.setEstado(true);
        return modelMapper.map(repositorio.save(objpro), ProductoDTO.class);
    }

    @Override
    public Page<ProductoDTO> findPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(
                pagina, cantidad, Sort.by("codigo").ascending());

        Page<ProductoEntity> page = repositorio.findAll(pageable);

        return page.map(m -> modelMapper.map(m, ProductoDTO.class));
    }

    @Override
    public Page<ProductoDTO> findCustomPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(
                pagina, cantidad, Sort.by("codigo").ascending());

        Page<ProductoEntity> page = repositorio.findAllCustom(pageable);

        return page.map(m -> modelMapper.map(m, ProductoDTO.class));
    }

}