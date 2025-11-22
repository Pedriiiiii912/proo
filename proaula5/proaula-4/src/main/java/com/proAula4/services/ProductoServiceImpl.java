package com.proAula4.services;

import com.proAula4.dto.ProductoVista;
import com.proAula4.model.Producto;
import com.proAula4.model.Proveedor;
import com.proAula4.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductoServiceImpl implements ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private ProveedorService proveedorService;

    @Override
    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    @Override
    public Producto guardarProducto(Producto producto) {

        // Validar que tenga usuario registrador
        if (producto.getRegistradoPor() == null || producto.getRegistradoPor().isEmpty()) {
            throw new IllegalArgumentException("El producto debe tener un usuario que lo registró.");
        }

        // Generar código si está vacío
        if (producto.getCodigoP() == null || producto.getCodigoP().isEmpty()) {
            String codigo = producto.generarCodigoProducto(productoRepository);
            producto.setCodigoP(codigo);
        }

        return productoRepository.save(producto);
    }

    @Override
    public Producto obtenerPorId(String id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + id));
    }

    @Override
    public void eliminarProducto(String id) {
        productoRepository.deleteById(id);
    }

    @Override
    public List<Producto> buscarPorIds(List<String> ids) {
        return productoRepository.findAllById(ids);
    }

    @Override
    public Page<Producto> buscarProductos(String query, Pageable pageable) {
        return productoRepository
                .findByDescripcionContainingIgnoreCaseOrCodigoPContainingIgnoreCaseOrMarcaContainingIgnoreCase(
                        query, query, query, pageable
                );
    }

    @Override
    public List<ProductoVista> listarProductosConProveedor() {

        List<Producto> productos = productoRepository.findAll();
        List<ProductoVista> listaVista = new ArrayList<>();

        for (Producto p : productos) {

            String nombreProveedor = "Sin proveedor";

            if (p.getProveedorId() != null && !p.getProveedorId().isEmpty()) {

                Proveedor proveedor = proveedorService.obtenerProveedorPorId(p.getProveedorId());

                if (proveedor != null) {
                    nombreProveedor = proveedor.getNombre();
                }
            }

            listaVista.add(new ProductoVista(p, nombreProveedor));
        }

        return listaVista;
    }
}
