package ferreteria_anitillana.Repository;

import ferreteria_anitillana.Conexion.Conexion;
import ferreteria_anitillana.Model.Almacen;
import ferreteria_anitillana.Model.Categoria;
import ferreteria_anitillana.Repository.Imp.CRUD;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.sql.PreparedStatement;

import java.util.Optional;
import java.util.Scanner;

public class RepoCategoriaProducto implements CRUD<Categoria, Integer> {

    @Override
    public List<Categoria> mostrarTodo() {
        List<Categoria> categorias = new ArrayList<>();
        String sql = "select *from categorias";
        try (Connection conexion = Conexion.getConexion(); Statement consulta = conexion.createStatement(); ResultSet resultado = consulta.executeQuery(sql)) {
            while (resultado.next()) {
                String id = resultado.getString("id_categoria");
                String nombre = resultado.getString("nombre_categoria");
                categorias.add(new Categoria(Integer.parseInt(id), nombre));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            System.getLogger(RepoCategoriaProducto.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return categorias;
    }

    @Override
    public Optional<Categoria> buscarId(Integer id) {
        Categoria categoria = null;
        String sql = "select *from categorias where id_categoria = " + id;
        try (Connection conexion = Conexion.getConexion(); Statement consulta = conexion.createStatement(); ResultSet resultado = consulta.executeQuery(sql)) {
            if (resultado.next()) {
                String idEntontrado = resultado.getString("id_categoria");
                String nombre = resultado.getString("nombre_categoria");

                categoria = new Categoria(Integer.parseInt(idEntontrado), nombre);
                return Optional.of(categoria);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            System.getLogger(RepoUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return Optional.empty();
    }

    @Override
    public Categoria guardar(Categoria t) {
        Connection conexion = null;
        PreparedStatement declaracion = null;
        Categoria categoria = null;
        String sql = "insert into categorias (nombre_categoria) values (?)";
        try {
            conexion = Conexion.getConexion();
            declaracion = conexion.prepareStatement(sql);
            declaracion.setString(1, t.getNombre_categoria());
            int filainsertada = declaracion.executeUpdate();
            if (filainsertada > 0) {
                conexion.close();
                declaracion.close();
                categoria = t;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            System.getLogger(RepoCliente.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return categoria;
    }

    @Override
    public Categoria actualizar(Integer id, Categoria t) {
        Connection conexion = null;
        PreparedStatement consulta = null;
        String sql = "update categorias set nombre_categoria = ? where id_categoria = ?";

        try {
            conexion = Conexion.getConexion();
            consulta = conexion.prepareStatement(sql);
            System.out.println("Delcaracion");
            consulta.setString(1, t.getNombre_categoria());
            consulta.setString(2, id.toString());
            System.out.println("Ingreso de datos");
            int result = consulta.executeUpdate();
            System.out.println("Ejecutado");
            if (result > 0) {
                conexion.close();
                consulta.close();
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
        String sql = "delete from categorias where id_categoria = ?";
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

    public Optional<Categoria> buscarNombre(String nombre) {

        String sql = "select *from categorias where nombre_categoria = '" + nombre + "'";
        try (Connection conexion = Conexion.getConexion(); Statement consulta = conexion.createStatement(); ResultSet resultado = consulta.executeQuery(sql)) {
            if (resultado.next()) {
                String idEntontrado = resultado.getString("id_categoria");
                String nombreEncontrado = resultado.getString("nombre_categoria");

                return Optional.of(new Categoria(Integer.parseInt(idEntontrado), nombreEncontrado));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            System.getLogger(RepoUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return Optional.empty();
    }

    
}
