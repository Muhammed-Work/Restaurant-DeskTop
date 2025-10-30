/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package BusnessLogic;

import java.util.List;
/**
 *
 * @author Moha
 * @param <T>
 */
public interface CrudRepository<T> {
    int Create(T entity);
    T Read(int id);
    List<T> ReadAll();
    boolean Update(int id, T entity);
    boolean Delete(int id);
}