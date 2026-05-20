/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Lab Informatika
 */
public class ModelSupply {
    private Integer id;
    private String nama, kontak, alamat;
    
    public Integer getId(){
        return id;
    }
    public void setId(Integer id){
        this.id=id;
    }
    
    public String getNama(){
        return nama;
    }
    public void setNama(String nama){
        this.nama=nama;
    }
    
    public String getKontak(){
        return kontak;
    }
    public void setKontak(String kontak){
        this.kontak=kontak;
    }
    
    public String getAlamat(){
        return alamat;
    }
    public void setAlamat(String alamat){
        this.alamat=alamat;
    }
}
