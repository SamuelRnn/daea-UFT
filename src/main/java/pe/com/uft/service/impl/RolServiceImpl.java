package pe.com.uft.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import pe.com.uft.dto.RolDTO;
import pe.com.uft.entity.RolEntity;
import pe.com.uft.repository.RolRepository;
import pe.com.uft.service.RolService;

@Service
public class RolServiceImpl implements RolService {

    private final RolRepository repositorio;
    private final ModelMapper modelMapper;

    public RolServiceImpl(RolRepository repositorio,
            ModelMapper modelMapper) {
        this.repositorio = repositorio;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<RolDTO> findAll() {
        List<RolEntity> lista = repositorio.findAll();
        return lista.stream().map(c -> modelMapper.map(c, RolDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<RolDTO> findAllCustom() {
        List<RolEntity> lista = repositorio.findAllCustom();
        return lista.stream().map(c -> modelMapper.map(c, RolDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public RolDTO findById(Long id) {
        RolEntity lista = repositorio.findById(id).get();
        return modelMapper.map(lista, RolDTO.class);
    }

    @Override
    public RolDTO add(RolDTO obj) {
        RolEntity objrol = modelMapper.map(obj, RolEntity.class);
        objrol.setCodigo(null);
        return modelMapper.map(repositorio.save(objrol), RolDTO.class);
    }

    @Override
    public RolDTO update(RolDTO obj, Long id) {
        RolEntity objrol = repositorio.findById(id).get();
        modelMapper.map(obj, objrol);
        return modelMapper.map(repositorio.save(objrol), RolDTO.class);
    }

    @Override
    public RolDTO delete(Long id) {
        RolEntity objrol = repositorio.findById(id).get();
        objrol.setEstado(false);
        return modelMapper.map(repositorio.save(objrol), RolDTO.class);
    }

    @Override
    public RolDTO enable(Long id) {
        RolEntity objrol = repositorio.findById(id).get();
        objrol.setEstado(true);
        return modelMapper.map(repositorio.save(objrol), RolDTO.class);
    }

    @Override
    public Page<RolDTO> findPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        Page<RolEntity> page = repositorio.findAll(pageable);
        return page.map(m -> modelMapper.map(m, RolDTO.class));
    }

    @Override
    public Page<RolDTO> findCustomPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        Page<RolEntity> page = repositorio.findAllCustom(pageable);
        return page.map(m -> modelMapper.map(m, RolDTO.class));
    }
}
