package pe.com.uft.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import pe.com.uft.dto.CanalventaDTO;
import pe.com.uft.entity.CanalventaEntity;
import pe.com.uft.repository.CanalventaRepository;
import pe.com.uft.service.CanalventaService;

@Service
public class CanalventaServiceImpl implements CanalventaService {

    private final CanalventaRepository repositorio;
    private final ModelMapper modelMapper;

    public CanalventaServiceImpl(CanalventaRepository repositorio,
            ModelMapper modelMapper) {
        this.repositorio = repositorio;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<CanalventaDTO> findAll() {
        List<CanalventaEntity> lista = repositorio.findAll();
        return lista.stream().map(c -> modelMapper.map(c, CanalventaDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<CanalventaDTO> findAllCustom() {
        List<CanalventaEntity> lista = repositorio.findAllCustom();
        return lista.stream().map(c -> modelMapper.map(c, CanalventaDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public CanalventaDTO findById(Long id) {
        CanalventaEntity lista = repositorio.findById(id).get();
        return modelMapper.map(lista, CanalventaDTO.class);
    }

    @Override
    public CanalventaDTO add(CanalventaDTO obj) {
        CanalventaEntity objcan = modelMapper.map(obj, CanalventaEntity.class);
        objcan.setCodigo(null);
        return modelMapper.map(repositorio.save(objcan), CanalventaDTO.class);
    }

    @Override
    public CanalventaDTO update(CanalventaDTO obj, Long id) {
        CanalventaEntity objcan = repositorio.findById(id).get();
        modelMapper.map(obj, objcan);
        return modelMapper.map(repositorio.save(objcan), CanalventaDTO.class);
    }

    @Override
    public CanalventaDTO delete(Long id) {
        CanalventaEntity objcan = repositorio.findById(id).get();
        objcan.setEstado(false);
        return modelMapper.map(repositorio.save(objcan), CanalventaDTO.class);
    }

    @Override
    public CanalventaDTO enable(Long id) {
        CanalventaEntity objcan = repositorio.findById(id).get();
        objcan.setEstado(true);
        return modelMapper.map(repositorio.save(objcan), CanalventaDTO.class);
    }

    @Override
    public Page<CanalventaDTO> findPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        Page<CanalventaEntity> page = repositorio.findAll(pageable);
        return page.map(m -> modelMapper.map(m, CanalventaDTO.class));
    }

    @Override
    public Page<CanalventaDTO> findCustomPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        Page<CanalventaEntity> page = repositorio.findAllCustom(pageable);
        return page.map(m -> modelMapper.map(m, CanalventaDTO.class));
    }
}