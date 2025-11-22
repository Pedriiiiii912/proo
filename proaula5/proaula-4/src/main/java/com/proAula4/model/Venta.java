package com.proAula4.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Document(collection = "ventas")
public class Venta implements Serializable {

    @Id
    private String id;

    private List<DetalleVenta> detallesVenta;

    private String codigoVenta;
    private LocalDateTime fechaVenta;
    private double total;

    private String registradoPor;

    public Venta() {
        this.codigoVenta = generarCodigoVenta();
        this.fechaVenta = LocalDateTime.now();
        this.total = 0.0;
    }

    public Venta(List<DetalleVenta> detalles) {
        this.detallesVenta = detalles;
        this.codigoVenta = generarCodigoVenta();
        this.fechaVenta = LocalDateTime.now();
        this.total = calcularTotal();
    }

    private String generarCodigoVenta() {
        int numero = new Random().nextInt(900) + 100; // 100–999
        return "PJFD-" + numero;
    }

    private double calcularTotal() {
        if (detallesVenta == null || detallesVenta.isEmpty()) {
            return 0.0;
        }

        return detallesVenta.stream()
                .mapToDouble(d -> d.getSubtotal() == null ? 0.0 : d.getSubtotal())
                .sum();
    }

    public void recalcularTotal() {
        this.total = calcularTotal();
    }

    // ===================== CÁLCULOS DINÁMICOS =====================
    public double getSubtotalArticulos() {
        return this.total;
    }

    public double getIva() {
        return this.total * 0.19;
    }

    public double getTotalFinal() {
        return this.total + getIva();
    }

    // ===================== GETTERS & SETTERS =====================

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<DetalleVenta> getDetallesVenta() {
        return detallesVenta;
    }

    public void setDetallesVenta(List<DetalleVenta> detallesVenta) {
        this.detallesVenta = detallesVenta;
        recalcularTotal();
    }

    public String getCodigoVenta() {
        return codigoVenta;
    }

    public void setCodigoVenta(String codigoVenta) {
        this.codigoVenta = codigoVenta;
    }

    public LocalDateTime getFechaVenta() {
        return fechaVenta;
    }

    public void setFechaVenta(LocalDateTime fechaVenta) {
        this.fechaVenta = fechaVenta;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getRegistradoPor() {
        return registradoPor;
    }

    public void setRegistradoPor(String registradoPor) {
        this.registradoPor = registradoPor;
    }
}
