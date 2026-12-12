package pe.com.uft.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import pe.com.uft.entity.TipodocumentoEntity;
import pe.com.uft.repository.generic.GenericoRepository;

@Repository
public interface TipodocumentoRepository extends GenericoRepository<TipodocumentoEntity, Long> {

    @Query("select t from TipodocumentoEntity t where t.estado=true")
    List<TipodocumentoEntity> findAllCustom();

    @Query("select t from TipodocumentoEntity t where t.estado=true")
    Page<TipodocumentoEntity> findAllCustom(Pageable pageable);
}