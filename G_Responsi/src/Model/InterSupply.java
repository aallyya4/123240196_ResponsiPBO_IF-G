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
public interface InterSupply {
    public void insert(ModelSupply supply);
    public void update(ModelSupply supply);    
    public void delete(int id);
    public List<ModelSupply> getAll();
    public List<ModelSupply> search(String keyword);    
}
