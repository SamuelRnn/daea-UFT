package pe.com.uft.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import pe.com.uft.entity.ProductoEntity;
import pe.com.uft.repository.generic.GenericoRepository;

@Repository
public interface ProductoRepository extends GenericoRepository<ProductoEntity, Long> {

    @Query("select p from ProductoEntity p where p.estado=true")
    List<ProductoEntity> findAllCustom();

    @Query("select p from ProductoEntity p where p.estado=true")
    Page<ProductoEntity> findAllCustom(Pageable pageable);
}