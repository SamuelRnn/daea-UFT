package pe.com.uft.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import pe.com.uft.entity.CanalventaEntity;
import pe.com.uft.repository.generic.GenericoRepository;

@Repository
public interface CanalventaRepository extends GenericoRepository<CanalventaEntity, Long> {

    @Query("select c from CanalventaEntity c where c.estado=true")
    List<CanalventaEntity> findAllCustom();

    @Query("select c from CanalventaEntity c where c.estado=true")
    Page<CanalventaEntity> findAllCustom(Pageable pageable);
}