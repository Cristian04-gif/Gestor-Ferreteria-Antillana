package ferreteria_anitillana.Repository;

import ferreteria_anitillana.Conexion.Conexion;
import ferreteria_anitillana.Model.Almacen;
import ferreteria_anitillana.Model.Categoria;
import ferreteria_anitillana.Model.Producto;
import ferreteria_anitillana.Repository.Imp.CRUD;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RepoAlmacen implements CRUD<Almacen, Integer> {

    private final RepoProducto repoProducto;

    public RepoAlmacen(RepoProducto repoProducto) {
        this.repoProducto = repoProducto;
    }

    @Override
    public List<Almacen> mostrarTodo() {
        List<Almacen> almacens = new ArrayList<>();
        String sql = "select *from almacen";
        try (Connection conexion = Conexion.getConexion(); Statement consulta = conexion.createStatement(); ResultSet resultado = consulta.executeQuery(sql)) {
            while (resultado.next()) {
                Integer id = resultado.getInt("id_movimiento");
                Integer idProducto = resultado.getInt("id_producto");
                Producto producto = repoProducto.buscarId(idProducto).orElseThrow();
                String moviento = resultado.getString("tipo_movimiento");
                Almacen.tipoMoviento tipoMoviiento = null;
                for (Almacen.tipoMoviento tipo : Almacen.tipoMoviento.values()) {
                    if (moviento.equalsIgnoreCase(tipo.name())) {
                        tipoMoviiento = tipo;
                        break;
                    }
                }
                int cantidad = resultado.getInt("cantidad");
                Date fechaMovimiendo = resultado.getDate("fecha_movimiento");
                almacens.add(new Almacen(id, producto, tipoMoviiento, cantidad, fechaMovimiendo));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            System.getLogger(RepoCategoriaProducto.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return almacens;
    }

    @Override
    public Optional<Almacen> buscarId(Integer id) {
        String sql = "select *from almacen where id_movimiento = " + id;
        try (Connection conexion = Conexion.getConexion(); Statement consulta = conexion.createStatement(); ResultSet resultado = consulta.executeQuery(sql)) {
            if (resultado.next()) {
                Integer idEncontrado = resultado.getInt("id_movimiento");
                Integer idProducto = resultado.getInt("id_producto");
                Producto producto = repoProducto.buscarId(idProducto).orElseThrow();
                String moviento = resultado.getString("tipo_movimiento");
                Almacen.tipoMoviento tipoMoviiento = null;
                for (Almacen.tipoMoviento tipo : Almacen.tipoMoviento.values()) {
                    if (moviento.equalsIgnoreCase(tipo.name())) {
                        tipoMoviiento = tipo;
                        break;
                    }
                }
                int cantidad = resultado.getInt("cantidad");
                Date fechaMovimiendo = resultado.getDate("fecha_movimiento");
                return Optional.of(new Almacen(idEncontrado, producto, tipoMoviiento, cantidad, fechaMovimiendo));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            System.getLogger(RepoUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return Optional.empty();
    }

    @Override
    public Almacen guardar(Almacen t) {
        Connection conexion = null;
        PreparedStatement declaracion = null;
        Almacen almacen = null;
        String sql = "insert into almacen (id_producto, tipo_movimiento, cantidad, fecha_movimiento) values (?,?,?,?)";
        Producto producto = repoProducto.buscarId(t.getProductos().getId_producto()).orElseThrow();
        try {
            conexion = Conexion.getConexion();
            declaracion = conexion.prepareStatement(sql);
            declaracion.setInt(1, producto.getId_producto());
            declaracion.setString(2, t.getMoviento().toString());
            declaracion.setInt(3, t.getCantidad());
            declaracion.setDate(4, (Date) t.getFecha_movimiento());
            int filainsertada = declaracion.executeUpdate();
            if (filainsertada > 0) {
                conexion.close();
                declaracion.close();
                almacen = t;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            System.getLogger(RepoCliente.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return almacen;
    }

    @Override
    public Almacen actualizar(Integer id, Almacen t) {
        Connection conexion = null;
        PreparedStatement declaracion = null;
        String sql = "update almacen set id_producto = ?, tipo_movimiento = ?, cantidad = ?, fecha_movimiento = ? where id_movimiento = ?";
        Producto producto = repoProducto.buscarId(t.getProductos().getId_producto()).orElseThrow();
        try {
            conexion = Conexion.getConexion();
            declaracion = conexion.prepareStatement(sql);
            declaracion.setInt(1, producto.getId_producto());
            declaracion.setString(2, t.getMoviento().toString());
            declaracion.setInt(3, t.getCantidad());
            declaracion.setDate(4, (Date) t.getFecha_movimiento());
            declaracion.setInt(5, id);
            int result = declaracion.executeUpdate();
            System.out.println("Ejecutado");
            if (result > 0) {
                conexion.close();
                declaracion.close();
                return t;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            System.getLogger(RepoCliente.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return null;
    }

    @Override
    public boolean eliminar(Integer id) {
        Connection conexion = null;
        PreparedStatement consulta = null;
        String sql = "delete from almacen where id_movimiento = ?";
        try {
            conexion = Conexion.getConexion();
            consulta = conexion.prepareStatement(sql);
            consulta.setString(1, id.toString());
            int res = consulta.executeUpdate();
            if (res > 0) {
                conexion.close();
                consulta.close();
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            System.getLogger(RepoCliente.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return false;
    }

   public List<Almacen> buscarAlmacensProductos(String nombreProducto){
       List<Almacen> almacens = new ArrayList<>();
       Producto producto =repoProducto.buscarNombre(nombreProducto).orElseThrow();
       String sql = "select *from almacen where id_producto = " + producto.getId_producto();
       try (Connection conexion = Conexion.getConexion(); Statement consulta = conexion.createStatement(); ResultSet resultado = consulta.executeQuery(sql)) {
            while (resultado.next()) {
                Integer idEncontrado = resultado.getInt("id_movimiento");
                String moviento = resultado.getString("tipo_movimiento");
                Almacen.tipoMoviento tipoMoviiento = null;
                for (Almacen.tipoMoviento tipo : Almacen.tipoMoviento.values()) {
                    if (moviento.equalsIgnoreCase(tipo.name())) {
                        tipoMoviiento = tipo;
                        break;
                    }
                }
                int cantidad = resultado.getInt("cantidad");
                Date fechaMovimiendo = resultado.getDate("fecha_movimiento");
                almacens.add(new Almacen(idEncontrado, producto, tipoMoviiento, cantidad, fechaMovimiendo));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            System.getLogger(RepoUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
       return almacens;
   }
   
   public List<Almacen> ordenarporEntrada(){
       List<Almacen> almacens = new ArrayList<>();
       String sql = "select *from almacen ORDER BY tipo_movimiento";
       try (Connection conexion = Conexion.getConexion(); Statement consulta = conexion.createStatement(); ResultSet resultado = consulta.executeQuery(sql)) {
            while (resultado.next()) {
                Integer idEncontrado = resultado.getInt("id_movimiento");
                Integer idProducto = resultado.getInt("id_producto");
                Producto producto = repoProducto.buscarId(idProducto).orElseThrow();
                String moviento = resultado.getString("tipo_movimiento");
                Almacen.tipoMoviento tipoMoviiento = null;
                for (Almacen.tipoMoviento tipo : Almacen.tipoMoviento.values()) {
                    if (moviento.equalsIgnoreCase(tipo.name())) {
                        tipoMoviiento = tipo;
                        break;
                    }
                }
                int cantidad = resultado.getInt("cantidad");
                Date fechaMovimiendo = resultado.getDate("fecha_movimiento");
                almacens.add(new Almacen(idEncontrado, producto, tipoMoviiento, cantidad, fechaMovimiendo));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            System.getLogger(RepoUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
       return almacens;
   }
   
   public List<Almacen> ordenarFecha(){
       List<Almacen> almacens = new ArrayList<>();
       String sql = "select *from almacen ORDER BY fecha_movimiento";
       try (Connection conexion = Conexion.getConexion(); Statement consulta = conexion.createStatement(); ResultSet resultado = consulta.executeQuery(sql)) {
            while (resultado.next()) {
                Integer idEncontrado = resultado.getInt("id_movimiento");
                Integer idProducto = resultado.getInt("id_producto");
                Producto producto = repoProducto.buscarId(idProducto).orElseThrow();
                String moviento = resultado.getString("tipo_movimiento");
                Almacen.tipoMoviento tipoMoviiento = null;
                for (Almacen.tipoMoviento tipo : Almacen.tipoMoviento.values()) {
                    if (moviento.equalsIgnoreCase(tipo.name())) {
                        tipoMoviiento = tipo;
                        break;
                    }
                }
                int cantidad = resultado.getInt("cantidad");
                Date fechaMovimiendo = resultado.getDate("fecha_movimiento");
                almacens.add(new Almacen(idEncontrado, producto, tipoMoviiento, cantidad, fechaMovimiendo));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            System.getLogger(RepoUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
       return almacens;
   }
}
