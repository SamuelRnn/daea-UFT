package pe.com.uft.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import pe.com.uft.dto.FormapagoDTO;
import pe.com.uft.entity.FormapagoEntity;
import pe.com.uft.repository.FormapagoRepository;
import pe.com.uft.service.FormapagoService;

@Service
public class FormapagoServiceImpl implements FormapagoService {

    private final FormapagoRepository repositorio;
    private final ModelMapper modelMapper;

    public FormapagoServiceImpl(FormapagoRepository repositorio,
            ModelMapper modelMapper) {
        this.repositorio = repositorio;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<FormapagoDTO> findAll() {
        List<FormapagoEntity> lista = repositorio.findAll();
        return lista.stream().map(c -> modelMapper.map(c, FormapagoDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<FormapagoDTO> findAllCustom() {
        List<FormapagoEntity> lista = repositorio.findAllCustom();
        return lista.stream().map(c -> modelMapper.map(c, FormapagoDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public FormapagoDTO findById(Long id) {
        FormapagoEntity lista = repositorio.findById(id).get();
        return modelMapper.map(lista, FormapagoDTO.class);
    }

    @Override
    public FormapagoDTO add(FormapagoDTO obj) {
        FormapagoEntity objforp = modelMapper.map(obj, FormapagoEntity.class);
        objforp.setCodigo(null);
        return modelMapper.map(repositorio.save(objforp), FormapagoDTO.class);
    }

    @Override
    public FormapagoDTO update(FormapagoDTO obj, Long id) {
        FormapagoEntity objforp = repositorio.findById(id).get();
        modelMapper.map(obj, objforp);
        return modelMapper.map(repositorio.save(objforp), FormapagoDTO.class);
    }

    @Override
    public FormapagoDTO delete(Long id) {
        FormapagoEntity objforp = repositorio.findById(id).get();
        objforp.setEstado(false);
        return modelMapper.map(repositorio.save(objforp), FormapagoDTO.class);
    }

    @Override
    public FormapagoDTO enable(Long id) {
        FormapagoEntity objforp = repositorio.findById(id).get();
        objforp.setEstado(true);
        return modelMapper.map(repositorio.save(objforp), FormapagoDTO.class);
    }

    @Override
    public Page<FormapagoDTO> findPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        Page<FormapagoEntity> page = repositorio.findAll(pageable);
        return page.map(m -> modelMapper.map(m, FormapagoDTO.class));
    }

    @Override
    public Page<FormapagoDTO> findCustomPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        Page<FormapagoEntity> page = repositorio.findAllCustom(pageable);
        return page.map(m -> modelMapper.map(m, FormapagoDTO.class));
    }
}
