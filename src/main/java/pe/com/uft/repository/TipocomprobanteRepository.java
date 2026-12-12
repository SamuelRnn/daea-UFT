package pe.com.uft.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import pe.com.uft.entity.TipocomprobanteEntity;
import pe.com.uft.repository.generic.GenericoRepository;

@Repository
public interface TipocomprobanteRepository extends GenericoRepository<TipocomprobanteEntity, Long> {

    @Query("select t from TipocomprobanteEntity t where t.estado=true")
    List<TipocomprobanteEntity> findAllCustom();

    @Query("select t from TipocomprobanteEntity t where t.estado=true")
    Page<TipocomprobanteEntity> findAllCustom(Pageable pageable);
}