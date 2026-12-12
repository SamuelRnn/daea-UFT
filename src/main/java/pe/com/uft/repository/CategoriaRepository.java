package pe.com.uft.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import pe.com.uft.entity.CategoriaEntity;
import pe.com.uft.repository.generic.GenericoRepository;

@Repository
public interface CategoriaRepository extends GenericoRepository<CategoriaEntity, Long> {

    @Query("select c from CategoriaEntity c where c.estado=true")
    List<CategoriaEntity> findAllCustom();

    @Query("select c from CategoriaEntity c where c.estado=true")
    Page<CategoriaEntity> findAllCustom(Pageable pageable);
}