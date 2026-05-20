/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Lab Informatika
 */
public class ModelBarang {
    private Integer id, stok;
    private String nama, kategori, status;
    
    public Integer getId(){
        return id;
    }
    public void setId(Integer id){
        this.id=id;
    }
    
    public Integer getStok(){
        return stok;
    }
    public void setStok(Integer stok){
        this.stok=stok;
    }
    
    public String getNama(){
        return nama;
    }
    public void setNama(String nama){
        this.nama=nama;
    }
    
    public String getKategori(){
        return kategori;
    }
    public void setKategori(String kategori){
        this.kategori=kategori;
    }
    
    public String getStatus(){
        return status;
    }
    public void setStatus(String status){
        this.status=status;
    }
}
