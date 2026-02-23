package dao;

import model.RepartidorBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RepartidorDAO {

    public int guardar(RepartidorBD r) {
        String sql = "INSERT INTO repartidor(nombre) VALUES (?)";
        try (Connection con = ConexionDB.conectar();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, r.getNombre());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    r.setId(id);
                    return id;
                }
            }
            return -1;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<RepartidorBD> listarTodos() {
        String sql = "SELECT id, nombre FROM repartidor ORDER BY id";
        List<RepartidorBD> out = new ArrayList<>();

        try (Connection con = ConexionDB.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                out.add(new RepartidorBD(rs.getInt("id"), rs.getString("nombre")));
            }
            return out;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public Integer buscarIdPorNombre(String nombre) {
        String sql = "SELECT id FROM repartidor WHERE nombre = ?";
        try (Connection con = ConexionDB.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombre);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt("id");
                return null;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public int obtenerOcrearPorNombre(String nombre) {
        Integer id = buscarIdPorNombre(nombre);
        if (id != null) return id;
        return guardar(new model.RepartidorBD(nombre));
    }
}
