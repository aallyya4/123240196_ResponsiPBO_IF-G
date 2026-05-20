/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import Model.Connector;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Lab Informatika
 */
public class DAObarang implements InterBarang{
    @Override
    public void insert(ModelBarang barang){
        try{
            String query = " INSERT INTO barang (nama,kategori,stok,status) VALUES (?,?,?,?);";
            PreparedStatement stm;
            stm = Connector.Connect().prepareStatement(query);
            stm.setString(1, barang.getNama());
            stm.setString(2, barang.getKategori());
            stm.setInt(3, barang.getStok());
            stm.setString(4, barang.getStatus());
            
            stm.executeUpdate();
            stm.close();
        } catch (SQLException e){
            System.out.println("Input Failed: "+ e.getLocalizedMessage());
        }
    }

    @Override
    public void update(ModelBarang barang) {
        try{
            String query = "Update barang SET nama=?,kategori=?,stok=?,status=? WHERE id=?;";
            PreparedStatement stm;
            stm = Connector.Connect().prepareStatement(query);
            stm.setString(1, barang.getNama());
            stm.setString(2, barang.getKategori());
            stm.setInt(3, barang.getStok());
            stm.setString(4, barang.getStatus());
            stm.setInt(5,barang.getId());
            
            stm.executeUpdate();
            stm.close();
        }catch(SQLException e){
            System.out.println("Update Failed: ("+e.getMessage()+")");
        }
    }

    @Override
    public void delete(int id) {
        try{
            String query = "DELETE FROM barang WHERE id=?";
            PreparedStatement stm;
            stm = Connector.Connect().prepareStatement(query);
            stm.setInt(1, id);
            stm.executeUpdate();
            stm.close();
        } catch (SQLException e){
            System.out.println("Delete Failed: ("+e.getMessage()+")");
        }
        
        
    }

    @Override
    public List<ModelBarang> getAll() {
        List<ModelBarang> ListBarang = null;
        try{
            ListBarang = new ArrayList<>();
            String query ="SELECT * FROM barang;";
            PreparedStatement stm;
            stm = (PreparedStatement) Connector.Connect().createStatement();
            ResultSet rs = stm.executeQuery(query);
            while(rs.next()){
                ModelBarang barang = new ModelBarang();
                barang.setId(rs.getInt("id"));
                barang.setNama(rs.getString("nama"));
                barang.setKategori(rs.getString("kategori"));
                barang.setStok(rs.getInt("stok"));
                barang.setStatus(rs.getString("status"));          
                
                ListBarang.add(barang);
            }
            stm.close();
        }catch (SQLException e){
            System.out.println("Delete Failed: ("+e.getLocalizedMessage()+")");
        }
        return ListBarang;
    }

    @Override
    public List<ModelBarang> search(String keyword) {
        List<ModelBarang> ListBarang = new ArrayList<>();
        try{
            String query = "SELECT * FROM barang WHERE kategori LIKE?";
            PreparedStatement stm;
            stm = Connector.Connect().prepareStatement(query);
            ResultSet rs = stm.executeQuery(query);
            while(rs.next()){
                ModelBarang barang = new ModelBarang();
                barang.setNama(rs.getString("nama"));
                barang.setKategori(rs.getString("kategori"));
                barang.setStok(rs.getInt("stok"));
                barang.setStatus(rs.getString("status"));          
                barang.setId(rs.getInt("id"));
                
                ListBarang.add(barang);
            }
        } catch (Exception e){
            e.printStackTrace();
        }
        return ListBarang;
    }    
}
