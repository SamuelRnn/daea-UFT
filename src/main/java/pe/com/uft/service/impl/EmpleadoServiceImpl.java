package pe.com.uft.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import pe.com.uft.dto.EmpleadoDTO;
import pe.com.uft.entity.RolEntity;
import pe.com.uft.entity.TipodocumentoEntity;
import pe.com.uft.entity.EmpleadoEntity;
import pe.com.uft.repository.EmpleadoRepository;
import pe.com.uft.service.EmpleadoService;

@Service
public class EmpleadoServiceImpl implements EmpleadoService {

    private final EmpleadoRepository repositorio;
    private final ModelMapper modelMapper;

    public EmpleadoServiceImpl(EmpleadoRepository repositorio,
            ModelMapper modelMapper) {
        this.repositorio = repositorio;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<EmpleadoDTO> findAll() {
        List<EmpleadoEntity> lista = repositorio.findAll();
        return lista.stream()
                .map(c -> modelMapper.map(c, EmpleadoDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<EmpleadoDTO> findAllCustom() {
        List<EmpleadoEntity> lista = repositorio.findAllCustom();
        return lista.stream()
                .map(c -> modelMapper.map(c, EmpleadoDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public EmpleadoDTO findById(Long id) {
        EmpleadoEntity lista = repositorio.findById(id).get();
        return modelMapper.map(lista, EmpleadoDTO.class);
    }

    @Override
    public EmpleadoDTO add(EmpleadoDTO obj) {

        EmpleadoEntity objemp = modelMapper.map(obj, EmpleadoEntity.class);
        objemp.setCodigo(null);

       

        // TipodocumentoEntity
        TipodocumentoEntity tipodocumento = new TipodocumentoEntity();
        tipodocumento.setCodigo(obj.getTipodocumento().getCodigo());
        objemp.setTipodocumento(tipodocumento);

        // RolEntity
        RolEntity rol = new RolEntity();
        rol.setCodigo(obj.getRol().getCodigo());
        objemp.setRol(rol);

        return modelMapper.map(repositorio.save(objemp), EmpleadoDTO.class);
    }

    @Override
    public EmpleadoDTO update(EmpleadoDTO obj, Long id) {

        EmpleadoEntity objemp = repositorio.findById(id).get();

        modelMapper.map(obj, objemp);

      

        // TipodocumentoEntity
        TipodocumentoEntity tipodocumento = new TipodocumentoEntity();
        tipodocumento.setCodigo(obj.getTipodocumento().getCodigo());
        objemp.setTipodocumento(tipodocumento);

        // RolEntity
        RolEntity rol = new RolEntity();
        rol.setCodigo(obj.getRol().getCodigo());
        objemp.setRol(rol);

        return modelMapper.map(repositorio.save(objemp), EmpleadoDTO.class);
    }

    @Override
    public EmpleadoDTO delete(Long id) {
        EmpleadoEntity objemp = repositorio.findById(id).get();
        objemp.setEstado(false);
        return modelMapper.map(repositorio.save(objemp), EmpleadoDTO.class);
    }

    @Override
    public EmpleadoDTO enable(Long id) {
        EmpleadoEntity objemp = repositorio.findById(id).get();
        objemp.setEstado(true);
        return modelMapper.map(repositorio.save(objemp), EmpleadoDTO.class);
    }

    @Override
    public Page<EmpleadoDTO> findPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(
                pagina, cantidad, Sort.by("codigo").ascending());

        Page<EmpleadoEntity> page = repositorio.findAll(pageable);

        return page.map(m -> modelMapper.map(m, EmpleadoDTO.class));
    }

    @Override
    public Page<EmpleadoDTO> findCustomPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(
                pagina, cantidad, Sort.by("codigo").ascending());

        Page<EmpleadoEntity> page = repositorio.findAllCustom(pageable);

        return page.map(m -> modelMapper.map(m, EmpleadoDTO.class));
    }

}
