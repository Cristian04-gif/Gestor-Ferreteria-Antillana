package ferreteria_anitillana.Repository;

import ferreteria_anitillana.Conexion.Conexion;
import ferreteria_anitillana.Model.Cliente;
import ferreteria_anitillana.Repository.Imp.CRUD;
import java.util.List;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Optional;

public class RepoCliente implements CRUD<Cliente, Integer> {

    @Override
    public List<Cliente> mostrarTodo() {
        List<Cliente> usuarios = new ArrayList<>();
        String sql = "select *from clientes";
        try (Connection conexion = Conexion.getConexion(); Statement consulta = conexion.createStatement(); ResultSet resultado = consulta.executeQuery(sql)) {

            while (resultado.next()) {
                String id = resultado.getString("id_cliente");
                String nombre = resultado.getString("nombre");
                String direccion = resultado.getString("direccion");
                String telefono = resultado.getString("telefono");
                usuarios.add(new Cliente(Integer.parseInt(id), nombre, direccion, telefono));
            }
        } catch (SQLException e) {
            e.printStackTrace(); // Es mejor loguear el error que solo retornar null
        } catch (ClassNotFoundException ex) {
            System.getLogger(RepoUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return usuarios;
    }

    @Override
    public Optional<Cliente> buscarId(Integer id) {
        Cliente cliente = null;
        String sql = "select *from clientes where id_cliente = " + id;
        try (Connection conexion = Conexion.getConexion(); Statement consulta = conexion.createStatement(); ResultSet resultado = consulta.executeQuery(sql)) {
            if (resultado.next()) {
                String idEntontrado = resultado.getString("id_cliente");
                String nombre = resultado.getString("nombre");
                String direccion = resultado.getString("direccion");
                String telefono = resultado.getString("telefono");
                cliente = new Cliente(Integer.parseInt(idEntontrado), nombre, direccion, telefono);
                return Optional.of(cliente);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            System.getLogger(RepoUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return Optional.empty();
    }

    @Override
    public Cliente guardar(Cliente t) {
        Connection conexion = null;
        PreparedStatement declaracion = null;
        Cliente cliente = null;
        String sql = "insert into clientes (nombre, direccion, telefono) values (?,?,?)";
        try {
            conexion = Conexion.getConexion();
            declaracion = conexion.prepareStatement(sql);
            declaracion.setString(1, t.getNombre());
            declaracion.setString(2, t.getDireccion());
            declaracion.setString(3, t.getTelefono());
            int filainsertada = declaracion.executeUpdate();
            if (filainsertada > 0) {
                conexion.close();
                declaracion.close();
                cliente = t;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            System.getLogger(RepoCliente.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return cliente;
    }

    @Override
    public Cliente actualizar(Integer id, Cliente t) {
        Connection conexion = null;
        PreparedStatement consulta = null;
        String sql = "update clientes set nombre = ? ,direccion = ? , telefono = ? where id_cliente = ?";

        try {
            conexion = Conexion.getConexion();
            consulta = conexion.prepareStatement(sql);
            System.out.println("Delcaracion");
            consulta.setString(1, t.getNombre());
            consulta.setString(2, t.getDireccion());
            consulta.setString(3, t.getDireccion());
            consulta.setString(4, id.toString());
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
        String sql = "delete from clientes where id_cliente = ?";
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

    public List<Cliente> buscarNombre(String nombreCliente) {
        
        List<Cliente> clientes = new ArrayList<>();
        String sql = "select *from clientes where nombre like '%" + nombreCliente + "%'";
        try (Connection conexion = Conexion.getConexion(); Statement consulta = conexion.createStatement(); ResultSet resultado = consulta.executeQuery(sql)) {
            while (resultado.next()) {
                String idEntontrado = resultado.getString("id_cliente");
                String nombre = resultado.getString("nombre");
                String direccion = resultado.getString("direccion");
                String telefono = resultado.getString("telefono");
                clientes.add(new Cliente(Integer.parseInt(idEntontrado), nombre, direccion, telefono));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            System.getLogger(RepoUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return clientes;
    }
    
    
}
