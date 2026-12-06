package cl.duoc.mi_foro.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cl.duoc.mi_foro.entity.CategoriaEntity;
import cl.duoc.mi_foro.entity.ForoEntity;

@Repository 
public interface CategoriaRepository extends JpaRepository<CategoriaEntity, Long> {
        Optional<CategoriaEntity> findByIdAndActivo(Long id, Integer activo);

        List<CategoriaEntity> findByActivo(Integer activo);
}
