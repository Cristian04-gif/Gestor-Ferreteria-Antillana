package ferreteria_anitillana.Model;

import java.time.LocalDate;
import java.util.Date;

public class Almacen {

    private Integer id_movimiento;
    private Producto productos;
    private tipoMoviento moviento;
    private Integer cantidad;
    private Date fecha_movimiento;

    public enum tipoMoviento {
        ENTRADA, SALIDA
    }

    public Almacen() {
    }

    public Almacen(Integer id_movimiento, Producto productos, tipoMoviento moviento, Integer cantidad, Date fecha_movimiento) {
        this.id_movimiento = id_movimiento;
        this.productos = productos;
        this.moviento = moviento;
        this.cantidad = cantidad;
        this.fecha_movimiento = fecha_movimiento;
    }

    public Integer getId_movimiento() {
        return id_movimiento;
    }

    public void setId_movimiento(Integer id_movimiento) {
        this.id_movimiento = id_movimiento;
    }

    public Producto getProductos() {
        return productos;
    }

    public void setProductos(Producto productos) {
        this.productos = productos;
    }

    public tipoMoviento getMoviento() {
        return moviento;
    }

    public void setMoviento(tipoMoviento moviento) {
        this.moviento = moviento;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Date getFecha_movimiento() {
        return fecha_movimiento;
    }

    public void setFecha_movimiento(Date fecha_movimiento) {
        this.fecha_movimiento = fecha_movimiento;
    }
    
    
}
