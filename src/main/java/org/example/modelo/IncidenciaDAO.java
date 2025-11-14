package org.example.modelo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class IncidenciaDAO {

    Conexion conexion = new Conexion();

    public boolean registrar(Incidencia in) {
        String sql = "INSERT INTO incidencia(tipo, aula, fecha, estado, descripcion) VALUES(?,?,?,?,?)";

        try (Connection con = conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, in.getTipo());
            ps.setString(2, in.getAula());
            ps.setString(3, in.getFecha());
            ps.setString(4, in.getEstado());
            ps.setString(5, in.getDescripcion());
            ps.execute();
            return true;

        } catch (Exception e) {
            System.out.println("Error al registrar: " + e.getMessage());
            return false;
        }
    }

    public List<Incidencia> listar() {
        List<Incidencia> lista = new ArrayList<>();
        String sql = "SELECT * FROM incidencia";

        try (Connection con = conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new Incidencia(
                        rs.getInt("id"),
                        rs.getString("tipo"),
                        rs.getString("aula"),
                        rs.getString("fecha"),
                        rs.getString("estado"),
                        rs.getString("descripcion")
                ));
            }
        } catch (Exception e) {
            System.out.println("Error al listar: " + e.getMessage());
        }
        return lista;
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM incidencia WHERE id=?";

        try (Connection con = conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.execute();
            return true;

        } catch (Exception e) {
            System.out.println("Error al eliminar: " + e.getMessage());
            return false;
        }
    }

    public boolean modificar(Incidencia in) {
        String sql = """
                UPDATE incidencia SET tipo=?, aula=?, fecha=?, estado=?, descripcion=?
                WHERE id=?
                """;

        try (Connection con = conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, in.getTipo());
            ps.setString(2, in.getAula());
            ps.setString(3, in.getFecha());
            ps.setString(4, in.getEstado());
            ps.setString(5, in.getDescripcion());
            ps.setInt(6, in.getId());

            ps.execute();
            return true;

        } catch (Exception e) {
            System.out.println("Error al modificar: " + e.getMessage());
            return false;
        }
    }

    public List<Incidencia> buscar(String texto) {
        List<Incidencia> lista = new ArrayList<>();
        String sql = """
                SELECT * FROM incidencia 
                WHERE tipo LIKE ? OR aula LIKE ? OR estado LIKE ?
                """;

        try (Connection con = conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String filtro = "%" + texto + "%";
            ps.setString(1, filtro);
            ps.setString(2, filtro);
            ps.setString(3, filtro);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                lista.add(new Incidencia(
                        rs.getInt("id"),
                        rs.getString("tipo"),
                        rs.getString("aula"),
                        rs.getString("fecha"),
                        rs.getString("estado"),
                        rs.getString("descripcion")
                ));
            }
        } catch (Exception e) {
            System.out.println("Error en búsqueda: " + e.getMessage());
        }

        return lista;
    }
}