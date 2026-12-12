package pe.com.uft.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import pe.com.uft.entity.FormapagoEntity;
import pe.com.uft.repository.generic.GenericoRepository;

@Repository
public interface FormapagoRepository extends GenericoRepository<FormapagoEntity, Long> {

    @Query("select f from FormapagoEntity f where f.estado=true")
    List<FormapagoEntity> findAllCustom();

    @Query("select f from FormapagoEntity f where f.estado=true")
    Page<FormapagoEntity> findAllCustom(Pageable pageable);
}