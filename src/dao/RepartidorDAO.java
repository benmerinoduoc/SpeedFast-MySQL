package dao;

import model.Repartidor;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RepartidorDAO {

    //Crea repartidor
    public void create(Repartidor r){
        String sql="INSERT INTO repartidores(nombre) VALUES (?)";
        try(Connection con = ConexionDB.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1,r.getNombre());
            ps.executeUpdate();
        }catch(SQLException e){ e.printStackTrace(); }
    }

    //Lee todos los repartidores
    public List<Repartidor> readAll(){
        List<Repartidor> lista = new ArrayList<>();
        String sql="SELECT * FROM repartidores";
        try(Connection con = ConexionDB.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)){
            while(rs.next()){
                lista.add(new Repartidor(rs.getInt("id"), rs.getString("nombre")));
            }
        }catch(SQLException e){ e.printStackTrace(); }
        return lista;
    }

    //Actualiza repartidor
    public void update(Repartidor r){
        String sql="UPDATE repartidores SET nombre=? WHERE id=?";
        try(Connection con = ConexionDB.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1,r.getNombre());
            ps.setInt(2,r.getId());
            ps.executeUpdate();
        }catch(SQLException e){ e.printStackTrace(); }
    }

    //Elimina repartidor
    public void delete(int id){
        String sql="DELETE FROM repartidores WHERE id=?";
        try(Connection con = ConexionDB.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1,id);
            ps.executeUpdate();
        }catch(SQLException e){ e.printStackTrace(); }
    }
}