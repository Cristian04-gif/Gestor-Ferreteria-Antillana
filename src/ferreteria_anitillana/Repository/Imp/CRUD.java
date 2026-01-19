package ferreteria_anitillana.Repository.Imp;

import ferreteria_anitillana.Conexion.Conexion;
import java.util.List;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Optional;

public interface CRUD<T, ID> {

    /*public static <T> List<T> mostrarTodo(String entidad, RowMapper<T> mapper) throws ClassNotFoundException {
        List<T> list = new ArrayList<>();
        String sql = "select *from " + entidad;
        try (Connection conexion = Conexion.getConexion(); Statement consulta = conexion.createStatement(); ResultSet resultado = consulta.executeQuery(sql)) {

            while (resultado.next()) {
                // Usamos el mapper para convertir la fila actual en un objeto T
                list.add(mapper.mapRow(resultado));
            }
        } catch (SQLException e) {
            e.printStackTrace(); // Es mejor loguear el error que solo retornar null
        }
        return list;

    }*/
    public List<T> mostrarTodo();

    public Optional<T> buscarId(ID id);

    public T guardar(T t);

    public T actualizar(ID id, T t);

    public boolean eliminar(ID id);
}
