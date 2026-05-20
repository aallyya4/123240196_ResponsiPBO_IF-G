/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Model;

import java.util.List;
/**
 *
 * @author Lab Informatika
 */
public interface InterBarang {
    public void insert(ModelBarang barang);
    public void update(ModelBarang barang);    
    public void delete(int id);
    public List<ModelBarang> getAll();
    public List<ModelBarang> search(String keyword);
}
