package ferreteria_anitillana.Repository;

import ferreteria_anitillana.Model.Usuario;
import ferreteria_anitillana.Repository.Imp.CRUD;
import java.util.List;
import ferreteria_anitillana.Conexion.Conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Optional;

public class RepoUsuario implements CRUD<Usuario, Integer> {

    @Override
    public List<Usuario> mostrarTodo() {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "select *from usuarios";
        try (Connection conexion = Conexion.getConexion(); Statement consulta = conexion.createStatement(); ResultSet resultado = consulta.executeQuery(sql)) {

            while (resultado.next()) {
                String id = resultado.getString("id_usuario");
                String nombreUsuario = resultado.getString("nombre_usuario");
                String clave = resultado.getString("clave");
                String nombre = resultado.getString("nombre");
                String apellido = resultado.getString("apellido");
                String departamento = resultado.getString("departamento");
                String puesto = resultado.getString("puesto");
                usuarios.add(new Usuario(Integer.parseInt(id), nombreUsuario, clave, nombre, apellido, departamento, puesto));
            }
        } catch (SQLException e) {
            e.printStackTrace(); // Es mejor loguear el error que solo retornar null
        } catch (ClassNotFoundException ex) {
            System.getLogger(RepoUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return usuarios;
    }

    @Override
    public Optional<Usuario> buscarId(Integer id) {
        Usuario usuario = null;
        String sql = "select *from usuarios where id_usuario = " + id;
        try (Connection conexion = Conexion.getConexion(); Statement consulta = conexion.createStatement(); ResultSet resultado = consulta.executeQuery(sql)) {
            if (resultado.next()) {
                String nombreUsuario = resultado.getString("nombre_usuario");
                String clave = resultado.getString("clave");
                String nombre = resultado.getString("nombre");
                String apellido = resultado.getString("apellido");
                String departamento = resultado.getString("departamento");
                String puesto = resultado.getString("puesto");
                usuario = new Usuario(id, nombreUsuario, clave, nombre, apellido, departamento, puesto);
                return Optional.of(usuario);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            System.getLogger(RepoUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return Optional.empty();
    }

    @Override
    public Usuario guardar(Usuario t) {
        Optional<Usuario> optional = buscarId(t.getId_usuario());
        Usuario usuario = null;
        String sql = "insert into usuarios (nombre_usuario, clave, nombre, apellido, departamento, puesto) values(?,?,?,?,?,?)";
        try {
            Connection conexion = Conexion.getConexion();
            PreparedStatement consulta = conexion.prepareStatement(sql);
            consulta.setString(1, t.getNombre_usuario());
            consulta.setString(2, t.getClave());
            consulta.setString(3, t.getNombre());
            consulta.setString(4, t.getApellido());
            consulta.setString(5, t.getDepartamento());
            consulta.setString(6, t.getPuesto());
            int result = consulta.executeUpdate();
            if (result > 0) {
                usuario = t;
                conexion.close();
                consulta.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            System.getLogger(RepoUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return usuario;
    }

    @Override
    public boolean eliminar(Integer id) {
        String sql = "delete from usuarios where id_usuario = ?";
        Connection conexion = null;
        PreparedStatement declaracion = null;
        ResultSet resultado = null;
        try {
            conexion = Conexion.getConexion();
            declaracion = conexion.prepareStatement(sql);
            declaracion.setString(1, id.toString());
            int res = declaracion.executeUpdate();
            if (res > 0) {
                conexion.close();
                declaracion.close();
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            System.getLogger(RepoUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return false;
    }

    @Override
    public Usuario actualizar(Integer id, Usuario t) {
        String sql = "update from usuarios set nombre_usuario = ?, clave = ?, nombre = ?, apellido = ?, departamento = ?, puesto = ? where id_usuario = ?";
        try {
            Connection conexion = Conexion.getConexion();
            PreparedStatement consulta = conexion.prepareStatement(sql);
            consulta.setString(1, t.getNombre_usuario());
            consulta.setString(2, t.getClave());
            consulta.setString(3, t.getNombre());
            consulta.setString(4, t.getApellido());
            consulta.setString(5, t.getDepartamento());
            consulta.setString(6, t.getPuesto());
            consulta.setString(7, id.toString());
            int result = consulta.executeUpdate();
            if (result > 0) {
                conexion.close();
                consulta.close();
                return t;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            System.getLogger(RepoUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return null;
    }

    public boolean iniciarSesion(String user, String password) throws ClassNotFoundException {

        Connection conexion = null;
        PreparedStatement consulta = null;
        ResultSet resultado = null;
        try {
            conexion = Conexion.getConexion();
            String sql = "select *from usuarios where nombre_usuario = ? and clave = ?";
            consulta = conexion.prepareStatement(sql);
            consulta.setString(1, user);
            consulta.setString(2, password);
            resultado = consulta.executeQuery();
            if (resultado.next()) {
                conexion.close();
                consulta.close();
                resultado.close();
                return true;
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return false;
    }
}