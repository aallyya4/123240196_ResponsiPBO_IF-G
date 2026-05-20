/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Lab Informatika
 */
public class DAOsupply {
    public void insert(ModelSupply supply){
        try{
            String query = " INSERT INTO supplier (nama,kontak,alamat) VALUES (?,?,?);";
            PreparedStatement stm;
            stm = Connector.Connect().prepareStatement(query);
            stm.setString(1, supply.getNama());
            stm.setString(2, supply.getKontak());
            stm.setString(3, supply.getAlamat());
            
            stm.executeUpdate();
            stm.close();
        } catch (SQLException e){
            System.out.println("Input Failed: "+ e.getLocalizedMessage());
        }
    }

    public void update(ModelSupply supply) {
        try{
            String query = "Update supplier SET nama=?,kontak=?,alamat=? WHERE id=?;";
            PreparedStatement stm;
            stm = Connector.Connect().prepareStatement(query);
            stm.setString(1, supply.getNama());
            stm.setString(2, supply.getKontak());
            stm.setString(3, supply.getAlamat());
            stm.setInt(4,supply.getId());
            
            stm.executeUpdate();
            stm.close();
        }catch(SQLException e){
            System.out.println("Update Failed: ("+e.getMessage()+")");
        }
    }

    public void delete(int id) {
        try{
            String query = "DELETE FROM supplier WHERE id=?";
            PreparedStatement stm;
            stm = Connector.Connect().prepareStatement(query);
            stm.setInt(1, id);
            stm.executeUpdate();
            stm.close();
        } catch (SQLException e){
            System.out.println("Delete Failed: ("+e.getMessage()+")");
        }
        
        
    }

    public List<ModelSupply> getAll() {
        List<ModelSupply> ListSupply = null;
        try{
            ListSupply = new ArrayList<>();
            String query ="SELECT * FROM supply;";
            PreparedStatement stm;
            stm = (PreparedStatement) Connector.Connect().createStatement();
            ResultSet rs = stm.executeQuery(query);
            while(rs.next()){
                ModelSupply supply = new ModelSupply();
                supply.setId(rs.getInt("id"));
                supply.setNama(rs.getString("nama"));
                supply.setKontak(rs.getString("kontak"));
                supply.setAlamat(rs.getString("alamat"));          
                
                ListSupply.add(supply);
            }
            stm.close();
        }catch (SQLException e){
            System.out.println("Delete Failed: ("+e.getLocalizedMessage()+")");
        }
        return ListSupply;
    }

    public List<ModelSupply> search(String keyword) {
        List<ModelSupply> ListSupply = new ArrayList<>();
        try{
            String query = "SELECT * FROM supplier WHERE nama LIKE?";
            PreparedStatement stm;
            stm = Connector.Connect().prepareStatement(query);
            ResultSet rs = stm.executeQuery(query);
            while(rs.next()){
                ModelSupply supply = new ModelSupply();
                supply.setNama(rs.getString("nama"));
                supply.setKontak(rs.getString("kontak"));
                supply.setAlamat(rs.getString("alamat"));          
                supply.setId(rs.getInt("id"));
                
                ListSupply.add(supply);
            }
        } catch (Exception e){
            e.printStackTrace();
        }
        return ListSupply;
    }
}
