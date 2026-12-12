package pe.com.uft.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import pe.com.uft.dto.MarcaDTO;
import pe.com.uft.entity.MarcaEntity;
import pe.com.uft.repository.MarcaRepository;
import pe.com.uft.service.MarcaService;

@Service
public class MarcaServiceImpl implements MarcaService {

    private final MarcaRepository repositorio;
    private final ModelMapper modelMapper;

    public MarcaServiceImpl(MarcaRepository repositorio,
            ModelMapper modelMapper) {
        this.repositorio = repositorio;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<MarcaDTO> findAll() {
        List<MarcaEntity> lista = repositorio.findAll();
        return lista.stream()
                .map(c -> modelMapper.map(c, MarcaDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<MarcaDTO> findAllCustom() {
        List<MarcaEntity> lista = repositorio.findAllCustom();
        return lista.stream()
                .map(c -> modelMapper.map(c, MarcaDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public MarcaDTO findById(Long id) {
        MarcaEntity lista = repositorio.findById(id).get();
        return modelMapper.map(lista, MarcaDTO.class);
    }

    @Override
    public MarcaDTO add(MarcaDTO obj) {
        MarcaEntity objmar = modelMapper.map(obj, MarcaEntity.class);
        objmar.setCodigo(null);

        return modelMapper.map(repositorio.save(objmar), MarcaDTO.class);
    }

    @Override
    public MarcaDTO update(MarcaDTO obj, Long id) {
        MarcaEntity objmar = repositorio.findById(id).get();
        modelMapper.map(obj, objmar);

        return modelMapper.map(repositorio.save(objmar), MarcaDTO.class);
    }

    @Override
    public MarcaDTO delete(Long id) {
        MarcaEntity objmar = repositorio.findById(id).get();
        objmar.setEstado(false);

        return modelMapper.map(repositorio.save(objmar), MarcaDTO.class);
    }

    @Override
    public MarcaDTO enable(Long id) {
        MarcaEntity objmar = repositorio.findById(id).get();
        objmar.setEstado(true);

        return modelMapper.map(repositorio.save(objmar), MarcaDTO.class);
    }

    @Override
    public Page<MarcaDTO> findPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(
                pagina, cantidad, Sort.by("codigo").ascending());

        Page<MarcaEntity> page = repositorio.findAll(pageable);

        return page.map(c -> modelMapper.map(c, MarcaDTO.class));
    }

    @Override
    public Page<MarcaDTO> findCustomPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(
                pagina, cantidad, Sort.by("codigo").ascending());

        Page<MarcaEntity> page = repositorio.findAllCustom(pageable);

        return page.map(c -> modelMapper.map(c, MarcaDTO.class));
    }
}
