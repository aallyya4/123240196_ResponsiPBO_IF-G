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
public class TabelBarang extends AbstractTableModel{
    List<ModelBarang> daftarBarang;
    String kolom [] = {"ID", "Nama", "Kategori", "Stok", "Status"};
    
    public TabelBarang(List<ModelBarang> daftarBarang){
        this.daftarBarang=daftarBarang;
    }
    
    public int getRowCount(){
        return daftarBarang.size();
    }
    public int getColumnCount(){
        return kolom.length;
    }
    
    public Object getValueAt(int rowIndex, int columnIndex){
        switch(columnIndex){
            case 0:
                return daftarBarang.get(rowIndex).getId();
            case 1:
                return daftarBarang.get(rowIndex).getNama();
            case 2:
                return daftarBarang.get(rowIndex).getKategori();
            case 3:
                return daftarBarang.get(rowIndex).getStok();
            case 4:
                return daftarBarang.get(rowIndex).getStatus();
            default:
                return null;
        }
    }
    public String getColumnName(int columnIndex){
        return kolom[columnIndex];
    }
}
