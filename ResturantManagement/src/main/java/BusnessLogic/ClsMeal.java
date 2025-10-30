 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BusnessLogic;
import Models.*;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Moha
 */
public class ClsMeal implements CrudRepository<Meal>{
    // Initialize the FILE_NAME variable with the correct path
    private static final String FILE_NAME;
    
    static {
        // Correctly setting the file path
        String currentPath = Paths.get("").toAbsolutePath().toString();
        String parentPath = Paths.get(currentPath).getParent().toString();
        FILE_NAME ="/D:\\ResturantManagementSystem\\ResturantManagement\\src\\main\\java\\DataStore\\Meals.txt";
    }

      @Override
    public int Create(Meal entity) {
        String newline  =entity.getName()+","+entity.getOfferNumber()+","+entity.getPrice();
        int b=  Helper.addLineToFile(newline, FILE_NAME);
        if(b!=-1){
            entity.setID(b);
        }
        return b;
    }

    @Override
public Meal Read(int id) {
    Meal meal = new Meal(); // Initialize the Meal object as null
    String line = Helper.ReadLine(id, FILE_NAME);
    String [] Data;
    if(line !=null){
        Data=line.split(",");
        meal.setID(Integer.parseInt(Data[0]));
        meal.setName(Data[1]);
        meal.setOfferNumber(Integer.parseInt(Data[2]));
        meal.setPrice(Float.parseFloat(Data[3]));
    }
    
    return meal; // Return the found meal or null if not found
}


    @Override
    public List<Meal> ReadAll() {
    List<String> fileLines=Helper.ReadAllLines(FILE_NAME);
    String [] Data;
    List<Meal> lstMeals=new ArrayList<>();

    for (int i=0;i<fileLines.size();i++) {

        Data=fileLines.get(i).split(",");
        Meal meal = new Meal();
        meal.setID(Integer.parseInt(Data[0]));
        meal.setName(Data[1]);
        meal.setOfferNumber(Integer.parseInt(Data[2]));
        meal.setPrice(Float.parseFloat(Data[3]));
        
        lstMeals.add(meal);        
    }

        return lstMeals;
        
    }

    @Override
    public boolean Update(int id, Meal entity) {
      String newline=id+","+entity.getName()+","+entity.getOfferNumber()+","+entity.getPrice();
        boolean b=  Helper.updateLineInFile(id, newline, FILE_NAME);
        return b;
    }

    @Override
    public boolean Delete(int id) {
        return true;
    }
    
}
