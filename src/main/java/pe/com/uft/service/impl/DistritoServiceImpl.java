package pe.com.uft.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import pe.com.uft.dto.DistritoDTO;
import pe.com.uft.entity.DistritoEntity;
import pe.com.uft.repository.DistritoRepository;
import pe.com.uft.service.DistritoService;

@Service
public class DistritoServiceImpl implements DistritoService {

    private final DistritoRepository repositorio;
    private final ModelMapper modelMapper;

    public DistritoServiceImpl(DistritoRepository repositorio,
            ModelMapper modelMapper) {
        this.repositorio = repositorio;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<DistritoDTO> findAll() {
        List<DistritoEntity> lista = repositorio.findAll();
        return lista.stream()
                .map(c -> modelMapper.map(c, DistritoDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<DistritoDTO> findAllCustom() {
        List<DistritoEntity> lista = repositorio.findAllCustom();
        return lista.stream()
                .map(c -> modelMapper.map(c, DistritoDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public DistritoDTO findById(Long id) {
        DistritoEntity lista = repositorio.findById(id).get();
        return modelMapper.map(lista, DistritoDTO.class);
    }

    @Override
    public DistritoDTO add(DistritoDTO obj) {
        DistritoEntity objdis = modelMapper.map(obj, DistritoEntity.class);
        objdis.setCodigo(null);

        return modelMapper.map(repositorio.save(objdis), DistritoDTO.class);
    }

    @Override
    public DistritoDTO update(DistritoDTO obj, Long id) {
        DistritoEntity objdis = repositorio.findById(id).get();
        modelMapper.map(obj, objdis);

        return modelMapper.map(repositorio.save(objdis), DistritoDTO.class);
    }

    @Override
    public DistritoDTO delete(Long id) {
        DistritoEntity objdis = repositorio.findById(id).get();
        objdis.setEstado(false);

        return modelMapper.map(repositorio.save(objdis), DistritoDTO.class);
    }

    @Override
    public DistritoDTO enable(Long id) {
        DistritoEntity objdis = repositorio.findById(id).get();
        objdis.setEstado(true);

        return modelMapper.map(repositorio.save(objdis), DistritoDTO.class);
    }

    @Override
    public Page<DistritoDTO> findPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(
                pagina, cantidad, Sort.by("codigo").ascending());

        Page<DistritoEntity> page = repositorio.findAll(pageable);

        return page.map(c -> modelMapper.map(c, DistritoDTO.class));
    }

    @Override
    public Page<DistritoDTO> findCustomPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(
                pagina, cantidad, Sort.by("codigo").ascending());

        Page<DistritoEntity> page = repositorio.findAllCustom(pageable);

        return page.map(c -> modelMapper.map(c, DistritoDTO.class));
    }
}
