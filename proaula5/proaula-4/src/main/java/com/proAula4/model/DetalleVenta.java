package com.proAula4.model;

public class DetalleVenta {

    private String idProducto;

    private Producto producto;

    // precioUnitario -> precio de VENTA (valorProdu + %ganancia)
    private Double precioUnitario;

    private Integer cantidad;

    // subtotal = precioUnitario * cantidad
    private Double subtotal;

    public DetalleVenta() {}

    public String getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(String idProducto) {
        this.idProducto = idProducto;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public Double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(Double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Double getSubtotal() {
        // si subtotal no está seteado, calcularlo con precioUnitario*cantidad
        if (subtotal == null) {
            double pu = precioUnitario == null ? 0.0 : precioUnitario;
            int c = cantidad == null ? 0 : cantidad;
            return pu * c;
        }
        return subtotal;
    }

    public void setSubtotal(Double subtotal) {
        this.subtotal = subtotal;
    }
}
