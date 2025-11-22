package com.proAula4.repository;

import com.proAula4.model.Producto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductoRepository extends MongoRepository<Producto, String> {
    Producto findBycodigoP(int codigoP);
    List<Producto> findAll();
    boolean existsByCodigoP(String codigo);

    Page<Producto> findByDescripcionContainingIgnoreCaseOrCodigoPContainingIgnoreCaseOrMarcaContainingIgnoreCase(
            String descripcion, String codigoP, String marca, Pageable pageable
    );

    @Query(value = "{}", fields = "{ stock : 1 }")
    Iterable<Producto> findAllStockOnly();


}

