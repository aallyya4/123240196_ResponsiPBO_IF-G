/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.*;
import View.*;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author Lab Informatika
 */
public class ControllerBarang {
    ViewBarang halamanTable;
    InputBarang halamanInput;
    EditBarang halamanEdit;
    
    InterBarang daobarang;
    List<ModelBarang> daftarbarang;
    
    public ControllerBarang(ViewBarang halamanTable){
        this.halamanTable = halamanTable;
        this.daobarang = new DAObarang();
    }
    public ControllerBarang(InputBarang halamanInput){
        this.halamanInput = halamanInput;
        this.daobarang = new DAObarang();
    }
    public ControllerBarang(EditBarang halamanEdit){
        this.halamanEdit = halamanEdit;
        this.daobarang = new DAObarang();
    }
    
    public void showAllBarang(){
        daftarbarang = daobarang.getAll();
        TabelBarang table = new TabelBarang(daftarbarang);
        halamanTable.getTableBarang().setModel(table);
    }
    
    public void insertBarang(){
        try{
            ModelBarang barangBaru = new ModelBarang();
            String nama = halamanInput.getInputNama();
            String kategori = halamanInput.getInputKategori();
            Integer stok = halamanInput.getInputStok();
            String status = halamanInput.getInputStatus();
            
            if(" ".equals(nama) || " ".equals(kategori) || " ".equals(stok) ||" ".equals(status)){
                throw new Exception("Data Tidak Boleh Kosong!!");
            }
            barangBaru.setNama(nama);
            barangBaru.setKategori(kategori);
            barangBaru.setStok(stok);
            barangBaru.setStatus(status);
            
            daobarang.insert(barangBaru);
            
            halamanInput.dispose();
            new ViewBarang();
        } catch(Exception e){
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }
    
    public void editBarang (int id){
        try{
            ModelBarang barangEdit = new ModelBarang();
            String nama = halamanEdit.getEditNama();
            String kategori = halamanEdit.getEditKategori();
            Integer stok = halamanEdit.getEditStok();
            String status = halamanEdit.getEditStatus();
            
            if(" ".equals(nama) || " ".equals(kategori) || " ".equals(stok) ||" ".equals(status)){
                throw new Exception("Data Tidak Boleh Kosong!!");
            }
            barangEdit.setId(id);
            barangEdit.setNama(nama);
            barangEdit.setKategori(kategori);
            barangEdit.setStok(stok);
            barangEdit.setStatus(status);
            
            daobarang.update(barangEdit);
            JOptionPane.showMessageDialog(null, "Berhasil Diedit");
            halamanEdit.dispose();
            new ViewBarang();
        } catch(Exception e){
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }
    
    public void deleteBarang(Integer baris){
        Integer id = (int) halamanTable.getTableBarang().getValueAt(baris,0);
        String nama = halamanTable.getTableBarang().getValueAt(baris,1).toString();
        
        int input = JOptionPane.showConfirmDialog(null, "hapus" + nama+ "?","Hapus kendaraan", JOptionPane.YES_NO_OPTION);
        if (input==0){
            daobarang.delete(id);
            JOptionPane.showMessageDialog(null, "berhasil Dihapus!");
            showAllBarang();
        }
    }
    
    public void cariBarang(String keyword){
        daftarbarang = daobarang.search(keyword);
        if(daftarbarang.isEmpty()){
            JOptionPane.showMessageDialog(null, "data tidak Ditemukan");
            showAllBarang();
        } else {
            TabelBarang table = new TabelBarang(daftarbarang);
            halamanTable.getTableBarang().setModel(table);
            JOptionPane.showMessageDialog(null, "data berhasil Ditemukan");
        }
    }
}
