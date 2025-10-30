/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BusnessLogic;

import Models.Helper;
import Models.Role;
import Models.User;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Moha
 */
public class ClsUser implements CrudRepository<User>{
   private static final String FILE_NAME;
    
    static {
        // Correctly setting the file path
        String currentPath = Paths.get("").toAbsolutePath().toString();
        String parentPath = Paths.get(currentPath).getParent().toString();
        FILE_NAME ="/D:\\ResturantManagementSystem\\ResturantManagement\\src\\main\\java\\DataStore\\Users.txt";
    }
    
    @Override
    public int Create(User entity) {
    String newline=entity.getName()+","+entity.getUserName()+","+entity.getPassword()+","+entity.getRole().name();
    int b=  Helper.addLineToFile(newline, FILE_NAME);
        if(b!=-1){
            entity.setID(b);
        }
        return b;
    }

    @Override
    public User Read(int id) {
       User user=new User();
       String line = Helper.ReadLine(id, FILE_NAME);
       String [] Data;
       if(line!=null){
           Data=line.split(",");
           user.setID(Integer.parseInt(Data[0]));
           user.setName(Data[1]);
           user.setUserName(Data[2]);
           user.setPassword(Data[3]);
           if (Data[4].equals("EMPLOYEE")){
           user.setRole(Role.EMPLOYEE);           
          }
           else{
               user.setRole(Role.CUSTOMER);
           }
       }
       return user;
    }

    @Override
    public List<User> ReadAll() {
    List<String> fileLines=Helper.ReadAllLines(FILE_NAME);
    String [] Data;
    List<User> lstUser=new ArrayList<>();
    
    for (int i=0;i<fileLines.size();i++) {
     Data=fileLines.get(i).split(",");
     User user=new User();
         user.setID(Integer.parseInt(Data[0]));
           user.setName(Data[1]);
           user.setUserName(Data[2]);
           user.setPassword(Data[3]);
           if (Data[4].equals("EMPLOYEE")){
           user.setRole(Role.EMPLOYEE);           
          }
           else{
               user.setRole(Role.CUSTOMER);
           }
           lstUser.add(user);
       }
    return lstUser;
    }

    @Override
    public boolean Update(int id, User entity) {
        String newline=id+","+entity.getName()+","+entity.getUserName()+","+entity.getPassword()+","+entity.getRole().toString();
        boolean b=  Helper.updateLineInFile(id, newline, FILE_NAME);
        return b;
    }

    @Override
    public boolean Delete(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
