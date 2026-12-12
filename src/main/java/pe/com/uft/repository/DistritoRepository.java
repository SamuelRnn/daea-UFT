package pe.com.uft.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import pe.com.uft.entity.DistritoEntity;
import pe.com.uft.repository.generic.GenericoRepository;

@Repository
public interface DistritoRepository extends GenericoRepository<DistritoEntity, Long> {

    @Query("select d from DistritoEntity d where d.estado=true")
    List<DistritoEntity> findAllCustom();

    @Query("select d from DistritoEntity d where d.estado=true")
    Page<DistritoEntity> findAllCustom(Pageable pageable);
}