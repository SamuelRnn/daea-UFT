package pe.com.uft.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import pe.com.uft.entity.MarcaEntity;
import pe.com.uft.repository.generic.GenericoRepository;

@Repository
public interface MarcaRepository extends GenericoRepository<MarcaEntity, Long> {

    @Query("select m from MarcaEntity m where m.estado=true")
    List<MarcaEntity> findAllCustom();

    @Query("select m from MarcaEntity m where m.estado=true")
    Page<MarcaEntity> findAllCustom(Pageable pageable);
}