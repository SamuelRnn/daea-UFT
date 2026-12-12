package pe.com.uft.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import pe.com.uft.entity.EmpleadoEntity;
import pe.com.uft.repository.generic.GenericoRepository;

@Repository
public interface EmpleadoRepository extends GenericoRepository<EmpleadoEntity, Long> {

    @Query("select e from EmpleadoEntity e where e.estado=true")
    List<EmpleadoEntity> findAllCustom();

    @Query("select e from EmpleadoEntity e where e.estado=true")
    Page<EmpleadoEntity> findAllCustom(Pageable pageable);
}