package ferreteria_anitillana.Model;

import java.math.BigDecimal;

public class DetalleVenta {

    private Integer id_detalle_venta;
    private Venta venta;
    private Producto producto;
    private Integer cantidad;
    private BigDecimal precio_unitario;

    public DetalleVenta() {
    }

    public DetalleVenta(Integer id_detalle_venta, Venta venta, Producto producto, Integer cantidad, BigDecimal precio_unitario) {
        this.id_detalle_venta = id_detalle_venta;
        this.venta = venta;
        this.producto = producto;
        this.cantidad = cantidad;
        this.precio_unitario = precio_unitario;
    }

    public Integer getId_detalle_venta() {
        return id_detalle_venta;
    }

    public void setId_detalle_venta(Integer id_detalle_venta) {
        this.id_detalle_venta = id_detalle_venta;
    }

    public Venta getVenta() {
        return venta;
    }

    public void setVenta(Venta venta) {
        this.venta = venta;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPrecio_unitario() {
        return precio_unitario;
    }

    public void setPrecio_unitario(BigDecimal precio_unitario) {
        this.precio_unitario = precio_unitario;
    }
    
    
}
