/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Lab Informatika
 */
public class TabelSupply {
    List<ModelSupply> daftarSupply;
    String kolom [] = {"ID", "Nama", "Kontak", "Alamat"};
    
    public TabelSupply(List<ModelSupply> daftarSupply){
        this.daftarSupply=daftarSupply;
    }
    
    public int getRowCount(){
        return daftarSupply.size();
    }
    public int getColumnCount(){
        return kolom.length;
    }
    
    public Object getValueAt(int rowIndex, int columnIndex){
        switch(columnIndex){
            case 0:
                return daftarSupply.get(rowIndex).getId();
            case 1:
                return daftarSupply.get(rowIndex).getNama();
            case 2:
                return daftarSupply.get(rowIndex).getKontak();
            case 3:
                return daftarSupply.get(rowIndex).getAlamat();
            default:
                return null;
        }
    }
    public String getColumnName(int columnIndex){
        return kolom[columnIndex];
    }
}
