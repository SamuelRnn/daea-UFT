package pe.com.uft.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import pe.com.uft.entity.ProveedorEntity;
import pe.com.uft.repository.generic.GenericoRepository;

@Repository
public interface ProveedorRepository extends GenericoRepository<ProveedorEntity, Long> {

    @Query("select p from ProveedorEntity p where p.estado=true")
    List<ProveedorEntity> findAllCustom();

    @Query("select p from ProveedorEntity p where p.estado=true")
    Page<ProveedorEntity> findAllCustom(Pageable pageable);
}