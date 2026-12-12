package pe.com.uft.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import pe.com.uft.dto.TipocomprobanteDTO;
import pe.com.uft.entity.TipocomprobanteEntity;
import pe.com.uft.repository.TipocomprobanteRepository;
import pe.com.uft.service.TipocomprobanteService;

@Service
@RequiredArgsConstructor
public class TipocomprobanteServiceImpl implements TipocomprobanteService {

    private final TipocomprobanteRepository repositorio;
    private final ModelMapper modelMapper;

    @Override
    public List<TipocomprobanteDTO> findAll() {
        return repositorio.findAll().stream()
                .map(objtipc -> modelMapper.map(objtipc, TipocomprobanteDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<TipocomprobanteDTO> findAllCustom() {
        return repositorio.findAllCustom().stream()
                .map(objtipc -> modelMapper.map(objtipc, TipocomprobanteDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public TipocomprobanteDTO findById(Long id) {
        TipocomprobanteEntity objtipc = repositorio.findById(id).get();
        return modelMapper.map(objtipc, TipocomprobanteDTO.class);
    }

    @Override
    public TipocomprobanteDTO add(TipocomprobanteDTO obj) {
        TipocomprobanteEntity objtipc = modelMapper.map(obj, TipocomprobanteEntity.class);
        objtipc.setCodigo(null);
        return modelMapper.map(repositorio.save(objtipc), TipocomprobanteDTO.class);
    }

    @Override
    public TipocomprobanteDTO update(TipocomprobanteDTO obj, Long id) {
        TipocomprobanteEntity objtipc = repositorio.findById(id).get();
        modelMapper.map(obj, objtipc);
        return modelMapper.map(repositorio.save(objtipc), TipocomprobanteDTO.class);
    }

    @Override
    public TipocomprobanteDTO delete(Long id) {
        TipocomprobanteEntity objtipc = repositorio.findById(id).get();
        objtipc.setEstado(false);
        return modelMapper.map(repositorio.save(objtipc), TipocomprobanteDTO.class);
    }

    @Override
    public TipocomprobanteDTO enable(Long id) {
        TipocomprobanteEntity objtipc = repositorio.findById(id).get();
        objtipc.setEstado(true);
        return modelMapper.map(repositorio.save(objtipc), TipocomprobanteDTO.class);
    }

    @Override
    public Page<TipocomprobanteDTO> findPage(int pagina, int cantidad) {
        return repositorio.findAll(
                PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending()))
                .map(objtipc -> modelMapper.map(objtipc, TipocomprobanteDTO.class));
    }

    @Override
    public Page<TipocomprobanteDTO> findCustomPage(int pagina, int cantidad) {
        return repositorio.findAllCustom(
                PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending()))
                .map(objtipc -> modelMapper.map(objtipc, TipocomprobanteDTO.class));
    }
}
