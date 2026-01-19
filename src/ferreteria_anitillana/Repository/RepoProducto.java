package ferreteria_anitillana.Repository;

import ferreteria_anitillana.Conexion.Conexion;
import ferreteria_anitillana.Model.Categoria;
import ferreteria_anitillana.Model.Producto;
import ferreteria_anitillana.Repository.Imp.CRUD;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.sql.PreparedStatement;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;

public class RepoProducto implements CRUD<Producto, Integer> {

    private final RepoCategoriaProducto repoCategoria;

    public RepoProducto(RepoCategoriaProducto repoCategoria) {
        this.repoCategoria = repoCategoria;
    }

    @Override
    public List<Producto> mostrarTodo() {
        List<Producto> productos = new ArrayList<>();
        String sql = "select *from productos";
        try (Connection conexion = Conexion.getConexion(); Statement consulta = conexion.createStatement(); ResultSet resultado = consulta.executeQuery(sql)) {
            while (resultado.next()) {
                Integer id = resultado.getInt("id_producto");
                String nombre = resultado.getString("nombre");
                String descripcion = resultado.getString("descripcion");
                BigDecimal precio = resultado.getBigDecimal("precio");
                int existencia = resultado.getInt("existencia");
                Integer idCategoria = resultado.getInt("id_categoria");
                Date fecha_ingreso = resultado.getDate("fecha_ingreso");
                Optional<Categoria> optional = this.repoCategoria.buscarId(idCategoria);

                productos.add(new Producto(id, nombre, descripcion, precio, existencia, optional.get(), fecha_ingreso));

            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            System.getLogger(RepoCategoriaProducto.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return productos;
    }

    @Override
    public Optional<Producto> buscarId(Integer id) {
        String sql = "select *from productos where id_producto = " + id;
        try (Connection conexion = Conexion.getConexion(); Statement consulta = conexion.createStatement(); ResultSet resultado = consulta.executeQuery(sql)) {
            if (resultado.next()) {
                Integer idEncontrado = resultado.getInt("id_producto");
                String nombre = resultado.getString("nombre");
                String descripcion = resultado.getString("descripcion");
                BigDecimal precio = resultado.getBigDecimal("precio");
                int existencia = resultado.getInt("existencia");
                Integer idCategoria = resultado.getInt("id_categoria");
                Date fecha_ingreso = resultado.getDate("fecha_ingreso");
                Optional<Categoria> optional = this.repoCategoria.buscarId(idCategoria);
                return Optional.of(new Producto(idEncontrado, nombre, descripcion, precio, existencia, optional.get(), fecha_ingreso));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            System.getLogger(RepoUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return Optional.empty();
    }

    @Override
    public Producto guardar(Producto t) {
        SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");
        if (t.getId_producto() != 0) {
            return null;
        }
        Connection conexion = null;
        PreparedStatement declaracion = null;
        Producto producto = null;
        String sql = "insert into productos (nombre, descripcion, precio, existencia, id_categoria, fecha_ingreso) values (?,?,?,?,?,?)";
        try {
            conexion = Conexion.getConexion();
            declaracion = conexion.prepareStatement(sql);
            declaracion.setString(1, t.getNombre());
            declaracion.setString(2, t.getDescripcion());
            declaracion.setBigDecimal(3, t.getPrecio());
            declaracion.setInt(4, t.getExistencia());
            Categoria categoria = repoCategoria.buscarId(t.getCategorias().getId_categoria()).orElseThrow();
            System.out.println("Cateogria: " + categoria.getNombre_categoria());
            declaracion.setInt(5, categoria.getId_categoria());
            Date fechaSQL = new Date(t.getFecha_ingreso().getTime());
            declaracion.setDate(6, fechaSQL);
            int filainsertada = declaracion.executeUpdate();
            if (filainsertada > 0) {
                conexion.close();
                declaracion.close();
                producto = t;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            System.getLogger(RepoCliente.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return producto;
    }

    @Override
    public Producto actualizar(Integer id, Producto t) {
        Connection conexion = null;
        PreparedStatement declaracion = null;
        String sql = "update productos set nombre = ?, descripcion = ?, precio = ?, existencia = ?, id_categoria = ?, fecha_ingreso = ? where id_producto = ?";

        try {
            conexion = Conexion.getConexion();
            declaracion = conexion.prepareStatement(sql);
            declaracion.setString(1, t.getNombre());
            declaracion.setString(2, t.getDescripcion());
            declaracion.setBigDecimal(3, t.getPrecio());
            declaracion.setInt(4, t.getExistencia());
            Categoria categoria = repoCategoria.buscarId(t.getCategorias().getId_categoria()).orElseThrow();
            System.out.println("Cateogria: " + categoria.getNombre_categoria());
            declaracion.setInt(5, categoria.getId_categoria());
            Date fechaSQL = new Date(t.getFecha_ingreso().getTime());
            declaracion.setDate(6, fechaSQL);
            declaracion.setInt(7, id);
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
        String sql = "delete from productos where id_producto = ?";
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

    public List<Producto> buscarXCategoria(String nombreCategoria) throws ClassNotFoundException {
        List<Producto> productos = new ArrayList<>();
        Categoria categoria = repoCategoria.buscarNombre(nombreCategoria).orElseThrow();
        String sql = "select *from productos where id_categoria = ?";
        Connection conexion = null;
        PreparedStatement consulta = null;
        ResultSet resultado = null;
        try {
            conexion = Conexion.getConexion();
            consulta = conexion.prepareStatement(sql);
            consulta.setInt(1, categoria.getId_categoria());
            resultado = consulta.executeQuery();
            while (resultado.next()) {
                int id = resultado.getInt(1);
                String nombre = resultado.getString(2);
                String descripcion = resultado.getString(3);
                BigDecimal precio = resultado.getBigDecimal(4);
                int stock = resultado.getInt(5);
                int idCategoria = resultado.getInt(6);
                Date fechaingreso = resultado.getDate(7);
                productos.add(new Producto(id, nombre, descripcion, precio, stock, categoria, fechaingreso));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return productos;
    }

    public Optional<Producto> buscarNombre(String nombreProdcuto) {
        String sql = "select *from productos where nombre = '" + nombreProdcuto+"'";
        try (Connection conexion = Conexion.getConexion(); Statement consulta = conexion.createStatement(); ResultSet resultado = consulta.executeQuery(sql)) {
            if (resultado.next()) {
                Integer idEncontrado = resultado.getInt("id_producto");
                String nombre = resultado.getString("nombre");
                String descripcion = resultado.getString("descripcion");
                BigDecimal precio = resultado.getBigDecimal("precio");
                int existencia = resultado.getInt("existencia");
                Integer idCategoria = resultado.getInt("id_categoria");
                Date fecha_ingreso = resultado.getDate("fecha_ingreso");
                Optional<Categoria> optional = this.repoCategoria.buscarId(idCategoria);
                return Optional.of(new Producto(idEncontrado, nombre, descripcion, precio, existencia, optional.get(), fecha_ingreso));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            System.getLogger(RepoUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return Optional.empty();
    }
}
