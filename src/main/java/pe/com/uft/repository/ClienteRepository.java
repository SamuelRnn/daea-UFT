package pe.com.uft.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import pe.com.uft.entity.ClienteEntity;
import pe.com.uft.repository.generic.GenericoRepository;

@Repository
public interface ClienteRepository extends GenericoRepository<ClienteEntity, Long> {

    @Query("select c from ClienteEntity c where c.estado=true")
    List<ClienteEntity> findAllCustom();

    @Query("select c from ClienteEntity c where c.estado=true")
    Page<ClienteEntity> findAllCustom(Pageable pageable);
}