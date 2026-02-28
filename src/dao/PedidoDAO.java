package dao;

import model.Pedido;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAO {

    //Crea pedido
    public void create(Pedido p){
        String sql="INSERT INTO pedidos(direccion,tipo,estado) VALUES (?,?,?)";
        try(Connection con = ConexionDB.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1,p.getDireccion());
            ps.setString(2,p.getTipo());
            ps.setString(3,p.getEstado());
            ps.executeUpdate();
        }catch(SQLException e){ e.printStackTrace(); }
    }

    //Lee todos los pedidos
    public List<Pedido> readAll(){
        List<Pedido> lista = new ArrayList<>();
        String sql="SELECT * FROM pedidos";
        try(Connection con = ConexionDB.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)){
            while(rs.next()){
                lista.add(new Pedido(rs.getInt("id"), rs.getString("direccion"),
                        rs.getString("tipo"), rs.getString("estado")));
            }
        }catch(SQLException e){ e.printStackTrace(); }
        return lista;
    }

    //Actualiza pedido
    public void update(Pedido p){
        String sql="UPDATE pedidos SET direccion=?, tipo=?, estado=? WHERE id=?";
        try(Connection con = ConexionDB.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1,p.getDireccion());
            ps.setString(2,p.getTipo());
            ps.setString(3,p.getEstado());
            ps.setInt(4,p.getId());
            ps.executeUpdate();
        }catch(SQLException e){ e.printStackTrace(); }
    }

    //Elimina pedido
    public void delete(int id){
        String sql="DELETE FROM pedidos WHERE id=?";
        try(Connection con = ConexionDB.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1,id);
            ps.executeUpdate();
        }catch(SQLException e){ e.printStackTrace(); }
    }
}