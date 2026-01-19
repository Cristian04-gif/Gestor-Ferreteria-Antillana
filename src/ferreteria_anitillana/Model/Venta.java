package ferreteria_anitillana.Model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;

public class Venta {

    private Integer id_venta;
    private Cliente clientes;
    private Date fecha_venta;
    private BigDecimal total_venta;
    private List<DetalleVenta> detalleVentas;

    public Venta(Integer id_venta, Cliente clientes, Date fecha_venta, BigDecimal total_venta, List<DetalleVenta> detalleVentas) {
        this.id_venta = id_venta;
        this.clientes = clientes;
        this.fecha_venta = fecha_venta;
        this.total_venta = total_venta;
        this.detalleVentas = detalleVentas;
    }

    public Integer getId_venta() {
        return id_venta;
    }

    public void setId_venta(Integer id_venta) {
        this.id_venta = id_venta;
    }

    public Cliente getClientes() {
        return clientes;
    }

    public void setClientes(Cliente clientes) {
        this.clientes = clientes;
    }

    public Date getFecha_venta() {
        return fecha_venta;
    }

    public void setFecha_venta(Date fecha_venta) {
        this.fecha_venta = fecha_venta;
    }

    public BigDecimal getTotal_venta() {
        return total_venta;
    }

    public void setTotal_venta(BigDecimal total_venta) {
        this.total_venta = total_venta;
    }

    public List<DetalleVenta> getDetalleVentas() {
        return detalleVentas;
    }

    public void setDetalleVentas(List<DetalleVenta> detalleVentas) {
        this.detalleVentas = detalleVentas;
    }

    

    @Override
    public String toString() {
        return "Venta{" + "id_venta=" + id_venta + ", clientes=" + clientes + ", fecha_venta=" + fecha_venta + ", total_venta=" + total_venta + '}';
    }

}
