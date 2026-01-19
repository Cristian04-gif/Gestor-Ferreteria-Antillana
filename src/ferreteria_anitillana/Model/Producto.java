package ferreteria_anitillana.Model;

import java.math.BigDecimal;
import java.util.Date;

public class Producto {

    private Integer id_producto;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private Integer existencia;
    private Categoria categorias;
    private Date fecha_ingreso;

    public Producto() {
    }

    public Producto(Integer id_producto, String nombre, String descripcion, BigDecimal precio, Integer existencia, Categoria categorias, Date fecha_ingreso) {
        this.id_producto = id_producto;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.existencia = existencia;
        this.categorias = categorias;
        this.fecha_ingreso = fecha_ingreso;
    }

    public Integer getId_producto() {
        return id_producto;
    }

    public void setId_producto(Integer id_producto) {
        this.id_producto = id_producto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public Integer getExistencia() {
        return existencia;
    }

    public void setExistencia(Integer existencia) {
        this.existencia = existencia;
    }

    public Categoria getCategorias() {
        return categorias;
    }

    public void setCategorias(Categoria categorias) {
        this.categorias = categorias;
    }

    public Date getFecha_ingreso() {
        return fecha_ingreso;
    }

    public void setFecha_ingreso(Date fecha_ingreso) {
        this.fecha_ingreso = fecha_ingreso;
    }

    
}
