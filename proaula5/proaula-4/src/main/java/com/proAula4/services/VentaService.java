package com.proAula4.services;

import com.proAula4.model.DetalleVenta;
import com.proAula4.model.Venta;
import java.util.List;

public interface VentaService {

    Venta guardarVenta(Venta venta);

    List<Venta> listarPorUsuario(String username);


    List<Venta> listarTodas();

    Venta obtenerVentaPorId(String id);

    void eliminarVenta(String id);
}
