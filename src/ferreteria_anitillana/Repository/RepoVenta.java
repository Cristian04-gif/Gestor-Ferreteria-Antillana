package ferreteria_anitillana.Repository;

import java.sql.PreparedStatement;

import ferreteria_anitillana.Conexion.Conexion;
import ferreteria_anitillana.Model.Cliente;
import ferreteria_anitillana.Model.DetalleVenta;
import ferreteria_anitillana.Model.Producto;
import ferreteria_anitillana.Model.Venta;
import ferreteria_anitillana.Repository.Imp.CRUD;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RepoVenta implements CRUD<Venta, Integer> {

    private RepoCliente repoCliente;
    private RepoProducto repoProducto;

    public RepoVenta(RepoCliente repoCliente, RepoProducto repoProducto) {
        this.repoCliente = repoCliente;
        this.repoProducto = repoProducto;
    }

    @Override
    public List<Venta> mostrarTodo() {
        List<Venta> ventas = new ArrayList<>();
        String sql = "select *from ventas";
        try (Connection conexion = Conexion.getConexion(); Statement consulta = conexion.createStatement(); ResultSet resultado = consulta.executeQuery(sql)) {
            while (resultado.next()) {
                int idventa = resultado.getInt(1);
                int idCliente = resultado.getInt(2);
                Date fecha = resultado.getDate(3);
                BigDecimal total = resultado.getBigDecimal(4);

                Cliente cliente = repoCliente.buscarId(idCliente).orElseThrow();
                List<DetalleVenta> detalleVentas = mostrarDetallesXVenta(idventa);
                conexion.close();
                consulta.close();

                ventas.add(new Venta(idventa, cliente, fecha, total, detalleVentas));
            }
        } catch (SQLException e) {
            e.printStackTrace(); // Es mejor loguear el error que solo retornar null
        } catch (ClassNotFoundException ex) {
            System.getLogger(RepoUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return ventas;
    }

    public List<DetalleVenta> mostrarDetallesXVenta(Integer idventa) {
        List<DetalleVenta> detalleVentas = new ArrayList<>();
        String sql = "select *from detalle_venta where id_venta = " + idventa;
        try (Connection conexion = Conexion.getConexion(); Statement consulta = conexion.createStatement(); ResultSet resultado = consulta.executeQuery(sql)) {
            while (resultado.next()) {
                int idDetalle = resultado.getInt(1);
                int idVentaEncontrado = resultado.getInt(2);
                int idProducto = resultado.getInt(3);
                int cantidad = resultado.getInt(4);
                BigDecimal precioUnitario = resultado.getBigDecimal(5);

                Venta venta = buscarId(idVentaEncontrado).orElseThrow();
                Producto producto = repoProducto.buscarId(idProducto).orElseThrow();

                detalleVentas.add(new DetalleVenta(idDetalle, venta, producto, cantidad, precioUnitario));
            }
        } catch (SQLException e) {
            e.printStackTrace(); // Es mejor loguear el error que solo retornar null
        } catch (ClassNotFoundException ex) {
            System.getLogger(RepoUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return detalleVentas;
    }

    public List<DetalleVenta> mostrarDetalles() {
        List<DetalleVenta> detalleVentas = new ArrayList<>();
        String sql = "select *from detalle_venta";
        try (Connection conexion = Conexion.getConexion(); Statement consulta = conexion.createStatement(); ResultSet resultado = consulta.executeQuery(sql)) {
            while (resultado.next()) {
                int idDetalle = resultado.getInt(1);
                int idVentaEncontrado = resultado.getInt(2);
                int idProducto = resultado.getInt(3);
                int cantidad = resultado.getInt(4);
                BigDecimal precioUnitario = resultado.getBigDecimal(5);

                Venta venta = buscarId(idVentaEncontrado).orElseThrow();
                Producto producto = repoProducto.buscarId(idProducto).orElseThrow();

                detalleVentas.add(new DetalleVenta(idDetalle, venta, producto, cantidad, precioUnitario));
            }
        } catch (SQLException e) {
            e.printStackTrace(); // Es mejor loguear el error que solo retornar null
        } catch (ClassNotFoundException ex) {
            System.getLogger(RepoUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return detalleVentas;
    }

    @Override
    public Optional<Venta> buscarId(Integer id) {
        String sql = "select *from ventas where id_venta = " + id;
        try (Connection conexion = Conexion.getConexion(); Statement consulta = conexion.createStatement(); ResultSet resultado = consulta.executeQuery(sql)) {
            if (resultado.next()) {
                int idventa = resultado.getInt(1);
                int idCliente = resultado.getInt(2);
                Date fecha = resultado.getDate(3);
                BigDecimal total = resultado.getBigDecimal(4);

                Cliente cliente = repoCliente.buscarId(idCliente).orElseThrow();
                //List<DetalleVenta> detalleVentas = mostrarDetalles(idventa);

                return Optional.of(new Venta(idventa, cliente, fecha, total, null));
            }
        } catch (SQLException e) {
            e.printStackTrace(); // Es mejor loguear el error que solo retornar null
        } catch (ClassNotFoundException ex) {
            System.getLogger(RepoUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return Optional.empty();
    }

    public List<Venta> buscarVentaCliente(String nombreCliente) {
        List<Venta> ventas = new ArrayList<>();
        Cliente cliente = repoCliente.buscarNombre(nombreCliente).getFirst();
        String sql = "select *from ventas where id_cliente = " + cliente.getId_cliente();
        try (Connection conexion = Conexion.getConexion(); Statement consulta = conexion.createStatement(); ResultSet resultado = consulta.executeQuery(sql)) {
            while (resultado.next()) {
                int idventa = resultado.getInt(1);
                Date fecha = resultado.getDate(3);
                BigDecimal total = resultado.getBigDecimal(4);
                ventas.add(new Venta(idventa, cliente, fecha, total, null));
            }
        } catch (SQLException e) {
            e.printStackTrace(); // Es mejor loguear el error que solo retornar null
        } catch (ClassNotFoundException ex) {
            System.getLogger(RepoUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        System.out.println("numero venta: " + ventas.size());
        return ventas;
    }

    public List<DetalleVenta> buscarDetallesXCliente(String nombreCliente) {
        List<DetalleVenta> detalleVentas = new ArrayList<>();
        List<Venta> ventas = buscarVentaCliente(nombreCliente);
        for (Venta venta : ventas) {
            String sql = "select *from detalle_venta where id_venta= " + venta.getId_venta();
            try (Connection conexion = Conexion.getConexion(); Statement consulta = conexion.createStatement(); ResultSet resultado = consulta.executeQuery(sql)) {
                while (resultado.next()) {
                    int id_detalle_venta = resultado.getInt(1);
                    int idProducto = resultado.getInt(3);
                    int cantidad = resultado.getInt(4);
                    BigDecimal precioUnitario = resultado.getBigDecimal(5);

                    Producto producto = repoProducto.buscarId(idProducto).orElseThrow();
                    detalleVentas.add(new DetalleVenta(id_detalle_venta, venta, producto, cantidad, precioUnitario));
                    System.out.println("Venta: " + venta.getId_venta());
                    System.out.println("Id detalle: " + id_detalle_venta);
                }
            } catch (SQLException e) {
                e.printStackTrace(); // Es mejor loguear el error que solo retornar null
            } catch (ClassNotFoundException ex) {
                System.getLogger(RepoUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }

        return detalleVentas;
    }

    @Override
    public Venta guardar(Venta t) {
        Connection conexion = null;
        PreparedStatement consulta = null;
        Cliente cliente = repoCliente.buscarId(t.getClientes().getId_cliente()).orElseThrow();

        String sql = "insert into ventas(id_cliente, fecha_venta, total_venta) values (?,?,?)";

        try {
            conexion = Conexion.getConexion();
            consulta = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            consulta.setInt(1, cliente.getId_cliente());
            Date fechaSQL = new java.sql.Date(t.getFecha_venta().getTime());
            consulta.setDate(2, fechaSQL);
            consulta.setBigDecimal(3, t.getTotal_venta());
            int res = consulta.executeUpdate();
            if (res > 0) {
                ResultSet resultSet = consulta.getGeneratedKeys();
                String id = "";
                if (resultSet.next()) {
                    long idGenerado = resultSet.getLong(1);
                    id = idGenerado + "";

                }
                conexion.close();
                consulta.close();
                return new Venta(Integer.parseInt(id), cliente, t.getFecha_venta(), t.getTotal_venta(), t.getDetalleVentas());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            System.getLogger(RepoVenta.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return null;
    }

    public Venta compras(Venta venta) throws ClassNotFoundException {
        Cliente cliente = repoCliente.buscarId(venta.getClientes().getId_cliente()).orElseThrow();
        venta.setClientes(cliente);

        Venta ventaGuardada = guardar(venta);
        double subTotal = 0;
        List<DetalleVenta> detalleVentas = new ArrayList<>();
        for (DetalleVenta detalle : ventaGuardada.getDetalleVentas()) {
            detalle.setVenta(ventaGuardada);
            Producto producto = repoProducto.buscarId(detalle.getProducto().getId_producto()).orElseThrow();
            detalle.setProducto(producto);
            detalle.setPrecio_unitario(producto.getPrecio());
            subTotal += detalle.getCantidad().doubleValue() * producto.getPrecio().doubleValue();
            DetalleVenta detalleVentaGuardada = guardarDetalle(detalle);
            detalleVentas.add(detalleVentaGuardada);
        }
        ventaGuardada.setDetalleVentas(detalleVentas);
        BigDecimal bd = new BigDecimal(subTotal);
        ventaGuardada.setTotal_venta(bd);
        Venta ventaActualizada = actualizar(ventaGuardada.getId_venta(), ventaGuardada);
        return ventaActualizada;
    }

    public DetalleVenta guardarDetalle(DetalleVenta detalleVenta) throws ClassNotFoundException {
        String sql = "insert into detalle_venta(id_venta, id_producto, cantidad, precio_unitario) values (?,?,?,?)";
        Connection conexion = null;
        PreparedStatement consulta = null;
        try {
            conexion = Conexion.getConexion();
            consulta = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            consulta.setInt(1, detalleVenta.getVenta().getId_venta());
            consulta.setInt(2, detalleVenta.getProducto().getId_producto());
            consulta.setInt(3, detalleVenta.getCantidad());
            consulta.setBigDecimal(4, detalleVenta.getPrecio_unitario());

            int res = consulta.executeUpdate();
            if (res > 0) {
                ResultSet resultSet = consulta.getGeneratedKeys();
                String id = "";
                if (resultSet.next()) {
                    long idGenerado = resultSet.getLong(1);
                    id = idGenerado + "";
                }
                conexion.close();
                consulta.close();
                return new DetalleVenta(Integer.parseInt(id), detalleVenta.getVenta(), detalleVenta.getProducto(), detalleVenta.getCantidad(), detalleVenta.getPrecio_unitario());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Venta actualizar(Integer id, Venta t) {
        String sql = "update ventas set id_cliente = ?, fecha_venta = ?, total_venta = ? where id_venta = ?";
        Connection conexion = null;
        PreparedStatement consulta = null;
        Cliente cliente = repoCliente.buscarId(t.getClientes().getId_cliente()).orElseThrow();
        try {
            conexion = Conexion.getConexion();
            consulta = conexion.prepareStatement(sql);
            consulta.setInt(1, cliente.getId_cliente());
            Date fechaSQL = new Date(t.getFecha_venta().getTime());
            consulta.setDate(2, fechaSQL);
            consulta.setBigDecimal(3, t.getTotal_venta());
            consulta.setInt(4, id);
            int res = consulta.executeUpdate();
            if (res > 0) {
                conexion.close();
                consulta.close();
                return buscarId(id).orElseThrow();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            System.getLogger(RepoVenta.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return null;
    }

    @Override
    public boolean eliminar(Integer id) {
        String sql = "delete from ventas where id_venta = ?";
        Connection conexion = null;
        PreparedStatement consulta = null;
        try {
            conexion = Conexion.getConexion();
            consulta = conexion.prepareStatement(sql);
            consulta.setInt(1, id);
            int res = consulta.executeUpdate();
            if (res > 0) {
                conexion.close();
                consulta.close();
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            System.getLogger(RepoVenta.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return false;
    }

    
}
