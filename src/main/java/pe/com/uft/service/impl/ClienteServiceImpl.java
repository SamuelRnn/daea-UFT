package pe.com.uft.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import pe.com.uft.dto.ClienteDTO;
import pe.com.uft.entity.DistritoEntity;
import pe.com.uft.entity.TipodocumentoEntity;
import pe.com.uft.entity.ClienteEntity;
import pe.com.uft.repository.ClienteRepository;
import pe.com.uft.service.ClienteService;

@Service
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository repositorio;
    private final ModelMapper modelMapper;

    public ClienteServiceImpl(ClienteRepository repositorio,
            ModelMapper modelMapper) {
        this.repositorio = repositorio;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<ClienteDTO> findAll() {
        List<ClienteEntity> lista = repositorio.findAll();
        return lista.stream()
                .map(c -> modelMapper.map(c, ClienteDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<ClienteDTO> findAllCustom() {
        List<ClienteEntity> lista = repositorio.findAllCustom();
        return lista.stream()
                .map(c -> modelMapper.map(c, ClienteDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public ClienteDTO findById(Long id) {
        ClienteEntity lista = repositorio.findById(id).get();
        return modelMapper.map(lista, ClienteDTO.class);
    }

    @Override
    public ClienteDTO add(ClienteDTO obj) {

        ClienteEntity objcli = modelMapper.map(obj, ClienteEntity.class);

        // asignamos null a codigo
        objcli.setCodigo(null);

        // cada clave foranea se mapea manual

        // DistritoEntity
        DistritoEntity distrito = new DistritoEntity();
        distrito.setCodigo(obj.getDistrito().getCodigo());
        objcli.setDistrito(distrito);

        // TipodocumentoEntity
        if (obj.getTipodocumento() != null
                && obj.getTipodocumento().getCodigo() != null) {

            TipodocumentoEntity tipodocumento = new TipodocumentoEntity();
            tipodocumento.setCodigo(obj.getTipodocumento().getCodigo());
            objcli.setTipodocumento(tipodocumento);

        } else {
            objcli.setTipodocumento(null);
        }

        return modelMapper.map(repositorio.save(objcli), ClienteDTO.class);
    }

    @Override
    public ClienteDTO update(ClienteDTO obj, Long id) {

        ClienteEntity objcli = repositorio.findById(id).get();

        modelMapper.map(obj, objcli);

        // cada clave foranea se mapea manual

        // DistritoEntity
        DistritoEntity distrito = new DistritoEntity();
        distrito.setCodigo(obj.getDistrito().getCodigo());
        objcli.setDistrito(distrito);

        // TipodocumentoEntity
        if (obj.getTipodocumento() != null
                && obj.getTipodocumento().getCodigo() != null) {

            TipodocumentoEntity tipodocumento = new TipodocumentoEntity();
            tipodocumento.setCodigo(obj.getTipodocumento().getCodigo());
            objcli.setTipodocumento(tipodocumento);

        } else {
            objcli.setTipodocumento(null);
        }

        return modelMapper.map(repositorio.save(objcli), ClienteDTO.class);
    }

    @Override
    public ClienteDTO delete(Long id) {
        ClienteEntity objcli = repositorio.findById(id).get();
        objcli.setEstado(false);
        return modelMapper.map(repositorio.save(objcli), ClienteDTO.class);
    }

    @Override
    public ClienteDTO enable(Long id) {
        ClienteEntity objcli = repositorio.findById(id).get();
        objcli.setEstado(true);
        return modelMapper.map(repositorio.save(objcli), ClienteDTO.class);
    }

    @Override
    public Page<ClienteDTO> findPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(
                pagina, cantidad, Sort.by("codigo").ascending());

        Page<ClienteEntity> page = repositorio.findAll(pageable);

        return page.map(m -> modelMapper.map(m, ClienteDTO.class));
    }

    @Override
    public Page<ClienteDTO> findCustomPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(
                pagina, cantidad, Sort.by("codigo").ascending());

        Page<ClienteEntity> page = repositorio.findAllCustom(pageable);

        return page.map(m -> modelMapper.map(m, ClienteDTO.class));
    }

}
