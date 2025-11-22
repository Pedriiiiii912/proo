package com.proAula4.model;

import com.proAula4.repository.ProductoRepository;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.Min;
import java.io.Serializable;
import java.util.Random;

@Document(collection = "productos")
public class Producto implements Serializable {

    @Id
    private String id;

    private String codigoP;
    private String categoria;
    private String descripcion;
    private String color;
    private String marca;
    private String talla;
    private String proveedorId;

    private String registradoPor;

    @Min(value = 0, message = "El stock no puede ser negativo")
    private int stock;

    @Min(value = 0, message = "El Valor del producto no puede ser negativo")
    private float valorProdu;

    // Se inicializa a null, y se maneja el valor por defecto en el constructor y getter
    private Double porcentajeGanancia;

    public Producto() {
        // Establecer 40.0% por defecto si se usa el constructor vacío
        this.porcentajeGanancia = 40.0;
    }

    public Producto(String codigoP, String descripcion, String proveedorId, String categoria,
                    String color, String marca, String talla, int stock, float valorProdu, Double porcentajeGanancia) {

        this.codigoP = codigoP;
        this.proveedorId = proveedorId;
        this.categoria = categoria;
        this.descripcion = descripcion;
        this.color = color;
        this.marca = marca;
        this.talla = talla;
        this.stock = stock;
        this.valorProdu = valorProdu;

        // Asignamos el 40.0 si el valor pasado al constructor es nulo
        this.porcentajeGanancia = (porcentajeGanancia == null || porcentajeGanancia.equals(0.0)) ? 40.0 : porcentajeGanancia;
    }

    // GETTERS & SETTERS
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCodigoP() {
        return codigoP;
    }

    public void setCodigoP(String codigoP) {
        this.codigoP = codigoP;
    }

    public String getProveedorId() {
        return proveedorId;
    }

    public void setProveedorId(String proveedorId) {
        this.proveedorId = proveedorId;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getTalla() {
        return talla;
    }

    public void setTalla(String talla) {
        this.talla = talla;
    }

    public float getValorProdu() {
        return valorProdu;
    }

    public void setValorProdu(float valorProdu) {
        this.valorProdu = valorProdu;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getRegistradoPor() {
        return registradoPor;
    }

    public void setRegistradoPor(String registradoPor) {
        this.registradoPor = registradoPor;
    }

    public Double getPorcentajeGanancia() {
        // Si por alguna razón el campo es nulo en BD, devuelve 40.0 para seguridad
        return porcentajeGanancia == null ? 40.0 : porcentajeGanancia;
    }

    public void setPorcentajeGanancia(Double porcentajeGanancia) {
        // Si el valor establecido es nulo o 0, usa 40.0
        this.porcentajeGanancia = (porcentajeGanancia == null || porcentajeGanancia.equals(0.0)) ? 40.0 : porcentajeGanancia;
    }

    // Generar código único PRD-XXXXXX (Se mantiene igual)
    public String generarCodigoProducto(ProductoRepository productoRepository) {
        String codigoGenerado;
        do {
            int numero = new Random().nextInt(1000000);
            codigoGenerado = "PRD-" + String.format("%06d", numero);
        } while (productoRepository.existsByCodigoP(codigoGenerado));
        return codigoGenerado;
    }
}