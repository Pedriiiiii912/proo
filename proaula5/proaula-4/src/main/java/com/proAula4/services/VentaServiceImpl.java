package com.proAula4.services;

import com.proAula4.model.DetalleVenta;
import com.proAula4.model.Producto;
import com.proAula4.model.Venta;
import com.proAula4.repository.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VentaServiceImpl implements VentaService {

    @Autowired
    private VentaRepository ventaRepository;

    @Autowired
    private ProductoService productoService;

    @Override
    public Venta guardarVenta(Venta venta) {

        // Asegurar que total esté recalculado
        venta.recalcularTotal();

        // Procesar cada detalle: validar stock y descontar
        for (DetalleVenta det : venta.getDetallesVenta()) {

            Producto p = det.getProducto();

            // Si producto no fue adjuntado, lo buscamos por id
            if (p == null && det.getIdProducto() != null) {
                p = productoService.obtenerPorId(det.getIdProducto());
            }

            if (p == null) {
                throw new RuntimeException("Producto inválido en detalle.");
            }

            if (p.getStock() < det.getCantidad()) {
                throw new RuntimeException("Stock insuficiente del producto: " + p.getDescripcion());
            }

            // Descontar stock
            p.setStock(p.getStock() - det.getCantidad());

            // Guardar producto actualizado (persistir nuevo stock)
            productoService.guardarProducto(p);
        }

        // Guardar venta (detalles ya contienen precioUnitario y subtotal)
        return ventaRepository.save(venta);
    }

    @Override
    public List<Venta> listarTodas() {
        return ventaRepository.findAll();
    }

    @Override
    public Venta obtenerVentaPorId(String id) {
        return ventaRepository.findById(id).orElse(null);
    }

    @Override
    public void eliminarVenta(String id) {
        ventaRepository.deleteById(id);
    }

    @Override
    public List<Venta> listarPorUsuario(String username) {
        return ventaRepository.findByRegistradoPor(username);
    }
}
