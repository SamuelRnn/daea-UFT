package pe.com.uft.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import pe.com.uft.dto.TipodocumentoDTO;
import pe.com.uft.entity.TipodocumentoEntity;
import pe.com.uft.repository.TipodocumentoRepository;
import pe.com.uft.service.TipodocumentoService;

@Service
public class TipodocumentoServiceImpl implements TipodocumentoService {

    private final TipodocumentoRepository repositorio;
    private final ModelMapper modelMapper;

    public TipodocumentoServiceImpl(TipodocumentoRepository repositorio,
            ModelMapper modelMapper) {
        this.repositorio = repositorio;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<TipodocumentoDTO> findAll() {
        List<TipodocumentoEntity> lista = repositorio.findAll();
        return lista.stream()
                .map(c -> modelMapper.map(c, TipodocumentoDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<TipodocumentoDTO> findAllCustom() {
        List<TipodocumentoEntity> lista = repositorio.findAllCustom();
        return lista.stream()
                .map(c -> modelMapper.map(c, TipodocumentoDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public TipodocumentoDTO findById(Long id) {
        TipodocumentoEntity lista = repositorio.findById(id).get();
        return modelMapper.map(lista, TipodocumentoDTO.class);
    }

    @Override
    public TipodocumentoDTO add(TipodocumentoDTO obj) {
        TipodocumentoEntity objtipd = modelMapper.map(obj, TipodocumentoEntity.class);
        objtipd.setCodigo(null);

        return modelMapper.map(repositorio.save(objtipd), TipodocumentoDTO.class);
    }

    @Override
    public TipodocumentoDTO update(TipodocumentoDTO obj, Long id) {
        TipodocumentoEntity objtipd = repositorio.findById(id).get();
        modelMapper.map(obj, objtipd);

        return modelMapper.map(repositorio.save(objtipd), TipodocumentoDTO.class);
    }

    @Override
    public TipodocumentoDTO delete(Long id) {
        TipodocumentoEntity objtipd = repositorio.findById(id).get();
        objtipd.setEstado(false);

        return modelMapper.map(repositorio.save(objtipd), TipodocumentoDTO.class);
    }

    @Override
    public TipodocumentoDTO enable(Long id) {
        TipodocumentoEntity objtipd = repositorio.findById(id).get();
        objtipd.setEstado(true);

        return modelMapper.map(repositorio.save(objtipd), TipodocumentoDTO.class);
    }

    @Override
    public Page<TipodocumentoDTO> findPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(
                pagina, cantidad, Sort.by("codigo").ascending());

        Page<TipodocumentoEntity> page = repositorio.findAll(pageable);

        return page.map(c -> modelMapper.map(c, TipodocumentoDTO.class));
    }

    @Override
    public Page<TipodocumentoDTO> findCustomPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(
                pagina, cantidad, Sort.by("codigo").ascending());

        Page<TipodocumentoEntity> page = repositorio.findAllCustom(pageable);

        return page.map(c -> modelMapper.map(c, TipodocumentoDTO.class));
    }
}
