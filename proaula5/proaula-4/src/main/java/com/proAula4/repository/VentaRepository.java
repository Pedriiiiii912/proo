package com.proAula4.repository;

import com.proAula4.model.Venta;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface VentaRepository extends MongoRepository<Venta, String> {
    boolean existsByCodigoVenta(String codigoVenta);

    @Query("{ 'fechaVenta' : { $gte: ?0, $lte: ?1 } }")
    List<Venta> findVentasDelMes(LocalDateTime inicio, LocalDateTime fin);

    List<Venta> findByRegistradoPor(String registradoPor);

}