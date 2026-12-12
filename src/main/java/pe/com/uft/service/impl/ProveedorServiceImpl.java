package pe.com.uft.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import pe.com.uft.dto.ProveedorDTO;
import pe.com.uft.entity.ProveedorEntity;
import pe.com.uft.repository.ProveedorRepository;
import pe.com.uft.service.ProveedorService;

@Service
public class ProveedorServiceImpl implements ProveedorService {

    private final ProveedorRepository repositorio;
    private final ModelMapper modelMapper;

    public ProveedorServiceImpl(ProveedorRepository repositorio,
            ModelMapper modelMapper) {
        this.repositorio = repositorio;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<ProveedorDTO> findAll() {
        List<ProveedorEntity> lista = repositorio.findAll();
        return lista.stream()
                .map(c -> modelMapper.map(c, ProveedorDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<ProveedorDTO> findAllCustom() {
        List<ProveedorEntity> lista = repositorio.findAllCustom();
        return lista.stream()
                .map(c -> modelMapper.map(c, ProveedorDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public ProveedorDTO findById(Long id) {
        ProveedorEntity lista = repositorio.findById(id).get();
        return modelMapper.map(lista, ProveedorDTO.class);
    }

    @Override
    public ProveedorDTO add(ProveedorDTO obj) {

        ProveedorEntity objprov = modelMapper.map(obj, ProveedorEntity.class);

        // asignamos null a codigo
        objprov.setCodigo(null);

        return modelMapper.map(repositorio.save(objprov), ProveedorDTO.class);
    }

    @Override
    public ProveedorDTO update(ProveedorDTO obj, Long id) {

        ProveedorEntity objprov = repositorio.findById(id).get();

        modelMapper.map(obj, objprov);

        return modelMapper.map(repositorio.save(objprov), ProveedorDTO.class);
    }

    @Override
    public ProveedorDTO delete(Long id) {
        ProveedorEntity objprov = repositorio.findById(id).get();
        objprov.setEstado(false);
        return modelMapper.map(repositorio.save(objprov), ProveedorDTO.class);
    }

    @Override
    public ProveedorDTO enable(Long id) {
        ProveedorEntity objprov = repositorio.findById(id).get();
        objprov.setEstado(true);
        return modelMapper.map(repositorio.save(objprov), ProveedorDTO.class);
    }

    @Override
    public Page<ProveedorDTO> findPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(
                pagina, cantidad, Sort.by("codigo").ascending());

        Page<ProveedorEntity> page = repositorio.findAll(pageable);

        return page.map(m -> modelMapper.map(m, ProveedorDTO.class));
    }

    @Override
    public Page<ProveedorDTO> findCustomPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(
                pagina, cantidad, Sort.by("codigo").ascending());

        Page<ProveedorEntity> page = repositorio.findAllCustom(pageable);

        return page.map(m -> modelMapper.map(m, ProveedorDTO.class));
    }

}
