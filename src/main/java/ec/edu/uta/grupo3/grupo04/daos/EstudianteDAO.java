package ec.edu.uta.grupo3.grupo04.daos;

import ec.edu.uta.grupo3.grupo04.connection.Conexion;
import ec.edu.uta.grupo3.grupo04.models.Estudiante;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EstudianteDAO {

    // ✅ LISTAR TODOS LOS ESTUDIANTES
    public List<Estudiante> listar() {
        List<Estudiante> lista = new ArrayList<>();
        String sql = "SELECT * FROM estudiantes";

        try (Connection conn = (Connection) Conexion.obtenerConexion();
             Statement stm = conn.createStatement();
             ResultSet rs = stm.executeQuery(sql)) {

            while (rs.next()) {
                Estudiante est = new Estudiante(
                        rs.getString("ced_est"),
                        rs.getString("ape_est"),
                        rs.getString("nom_est"),
                        rs.getString("dir_est"),
                        rs.getString("tel_est")
                );
                lista.add(est);
            }

        } catch (Exception e) {
            System.out.println("Error al listar estudiantes: " + e.getMessage());
        }
        return lista;
    }

    // ✅ AGREGAR ESTUDIANTE
    public Estudiante agregar(Estudiante e) {
        String sql = "INSERT INTO estudiantes (ced_est, ape_est, nom_est, dir_est, tel_est) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = (Connection) Conexion.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, e.getCed_est());
            ps.setString(2, e.getApe_est());
            ps.setString(3, e.getNom_est());
            ps.setString(4, e.getDir_est());
            ps.setString(5, e.getTel_est());

            ps.executeUpdate();
            return e;

        } catch (Exception ex) {
            System.out.println("Error al agregar estudiante: " + ex.getMessage());
            return null;
        }
    }

    // ✅ ACTUALIZAR ESTUDIANTE
    public boolean actualizarEstudiante(Estudiante e) {
        String sql = "UPDATE estudiantes SET ape_est=?, nom_est=?, dir_est=?, tel_est=? WHERE ced_est=?";

        try (Connection conn = (Connection) Conexion.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, e.getNom_est());
            ps.setString(2, e.getApe_est());
            ps.setString(3, e.getDir_est());
            ps.setString(4, e.getTel_est());
            ps.setString(5, e.getCed_est());

            int filas = ps.executeUpdate();
            return filas > 0;

        } catch (Exception ex) {
            System.out.println("Error al actualizar estudiante: " + ex.getMessage());
            return false;
        }
    }

    // ✅ ELIMINAR ESTUDIANTE POR CÉDULA
    public boolean eliminar(String cedula) {
        String sql = "DELETE FROM estudiantes WHERE ced_est=?";

        try (Connection conn = (Connection) Conexion.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, cedula);
            int filas = ps.executeUpdate();
            return filas > 0;

        } catch (Exception ex) {
            System.out.println("Error al eliminar estudiante: " + ex.getMessage());
            return false;
        }
    }
}
