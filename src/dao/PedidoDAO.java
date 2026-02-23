package dao;

import model.EstadoPedido;
import model.Pedido;
import model.TipoPedido;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAO {

    public boolean existeId(int id) {
        String sql = "SELECT 1 FROM pedido WHERE id = ?";
        try (Connection con = ConexionDB.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error verificando ID del pedido", e);
        }
    }

    public void guardar(Pedido p) {
        String sql = "INSERT INTO pedido(id, direccion, tipo, estado) VALUES (?, ?, ?, ?)";
        try (Connection con = ConexionDB.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, p.getId());
            ps.setString(2, p.getDireccionEntrega());
            ps.setString(3, p.getTipo().name());
            ps.setString(4, p.getEstado().name());

            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error guardando pedido en BD", e);
        }
    }

    public List<Pedido> listarTodos() {
        String sql = "SELECT id, direccion, tipo, estado FROM pedido ORDER BY id DESC";
        List<Pedido> out = new ArrayList<>();

        try (Connection con = ConexionDB.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String dir = rs.getString("direccion");
                TipoPedido tipo = TipoPedido.valueOf(rs.getString("tipo"));
                EstadoPedido estado = EstadoPedido.valueOf(rs.getString("estado"));

                Pedido p = new Pedido(id, dir, tipo);
                p.setEstado(estado);
                out.add(p);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error listando pedidos", e);
        }

        return out;
    }
    public void actualizarEstado(int idPedido, EstadoPedido estado) {
        String sql = "UPDATE pedido SET estado = ? WHERE id = ?";
        try (Connection con = ConexionDB.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, estado.name());
            ps.setInt(2, idPedido);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}