package dao;

import model.Entrega;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EntregaDAO {

    //Crea entrega
    public void create(Entrega e){
        String sql="INSERT INTO entregas(id_pedido,id_repartidor,fecha,hora) VALUES (?,?,?,?)";
        try(Connection con = ConexionDB.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1,e.getIdPedido());
            ps.setInt(2,e.getIdRepartidor());
            ps.setDate(3,e.getFecha());
            ps.setTime(4,e.getHora());
            ps.executeUpdate();
        }catch(SQLException ex){ ex.printStackTrace(); }
    }

    //Lee todas las entregas
    public List<Entrega> readAll(){
        List<Entrega> lista = new ArrayList<>();
        String sql="SELECT * FROM entregas";
        try(Connection con = ConexionDB.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)){
            while(rs.next()){
                lista.add(new Entrega(rs.getInt("id"),
                        rs.getInt("id_pedido"),
                        rs.getInt("id_repartidor"),
                        rs.getDate("fecha"),
                        rs.getTime("hora")));
            }
        }catch(SQLException ex){ ex.printStackTrace(); }
        return lista;
    }

    //Actualiza entrega
    public void update(Entrega e){
        String sql="UPDATE entregas SET id_pedido=?, id_repartidor=?, fecha=?, hora=? WHERE id=?";
        try(Connection con = ConexionDB.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1,e.getIdPedido());
            ps.setInt(2,e.getIdRepartidor());
            ps.setDate(3,e.getFecha());
            ps.setTime(4,e.getHora());
            ps.setInt(5,e.getId());
            ps.executeUpdate();
        }catch(SQLException ex){ ex.printStackTrace(); }
    }

    //Elimina entrega
    public void delete(int id){
        String sql="DELETE FROM entregas WHERE id=?";
        try(Connection con = ConexionDB.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1,id);
            ps.executeUpdate();
        }catch(SQLException ex){ ex.printStackTrace(); }
    }
}