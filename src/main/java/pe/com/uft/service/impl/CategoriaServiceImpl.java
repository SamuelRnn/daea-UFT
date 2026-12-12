package pe.com.uft.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import pe.com.uft.dto.CategoriaDTO;
import pe.com.uft.entity.CategoriaEntity;
import pe.com.uft.repository.CategoriaRepository;
import pe.com.uft.service.CategoriaService;

@Service
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository repositorio;
    private final ModelMapper modelMapper;

    public CategoriaServiceImpl(CategoriaRepository repositorio,
            ModelMapper modelMapper) {
        this.repositorio = repositorio;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<CategoriaDTO> findAll() {
        List<CategoriaEntity> lista = repositorio.findAll();
        return lista.stream()
                .map(c -> modelMapper.map(c, CategoriaDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<CategoriaDTO> findAllCustom() {
        List<CategoriaEntity> lista = repositorio.findAllCustom();
        return lista.stream()
                .map(c -> modelMapper.map(c, CategoriaDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public CategoriaDTO findById(Long id) {
        CategoriaEntity lista = repositorio.findById(id).get();
        return modelMapper.map(lista, CategoriaDTO.class);
    }

    @Override
    public CategoriaDTO add(CategoriaDTO obj) {
        CategoriaEntity objcat = modelMapper.map(obj, CategoriaEntity.class);
        objcat.setCodigo(null);

        return modelMapper.map(repositorio.save(objcat), CategoriaDTO.class);
    }

    @Override
    public CategoriaDTO update(CategoriaDTO obj, Long id) {
        CategoriaEntity objcat = repositorio.findById(id).get();
        modelMapper.map(obj, objcat);

        return modelMapper.map(repositorio.save(objcat), CategoriaDTO.class);
    }

    @Override
    public CategoriaDTO delete(Long id) {
        CategoriaEntity objcat = repositorio.findById(id).get();
        objcat.setEstado(false);

        return modelMapper.map(repositorio.save(objcat), CategoriaDTO.class);
    }

    @Override
    public CategoriaDTO enable(Long id) {
        CategoriaEntity objcat = repositorio.findById(id).get();
        objcat.setEstado(true);

        return modelMapper.map(repositorio.save(objcat), CategoriaDTO.class);
    }

    @Override
    public Page<CategoriaDTO> findPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(
                pagina, cantidad, Sort.by("codigo").ascending());

        Page<CategoriaEntity> page = repositorio.findAll(pageable);

        return page.map(c -> modelMapper.map(c, CategoriaDTO.class));
    }

    @Override
    public Page<CategoriaDTO> findCustomPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(
                pagina, cantidad, Sort.by("codigo").ascending());

        Page<CategoriaEntity> page = repositorio.findAllCustom(pageable);

        return page.map(c -> modelMapper.map(c, CategoriaDTO.class));
    }
}
