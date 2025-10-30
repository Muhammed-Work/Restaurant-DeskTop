/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BusnessLogic;
import Models.Order;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Moha
 */
public class ClsOrder implements CrudRepository<Order>{
        // Initialize the FILE_NAME variable with the correct path
    private static final String FILE_NAME;
    private final ObjectMapper mapper = new ObjectMapper();

    
    static {
        // Correctly setting the file path
        String currentPath = Paths.get("").toAbsolutePath().toString();
        String parentPath = Paths.get(currentPath).getParent().toString();
        FILE_NAME ="/D:\\ResturantManagementSystem\\ResturantManagement\\src\\main\\java\\DataStore\\Orders.json";
    }
    public int Create(Order entity){
        try {
            File file = new File(FILE_NAME);

            // Step 1: Create the file if it doesn't exist
            if (!file.exists()) {
                file.createNewFile();
            }
            
            // Step 2: Read existing orders (handle empty file gracefully)
            List<Order> lstOrder;
            int nextID=0;
            if (file.length() == 0) {
                lstOrder = new ArrayList<>();
            } else {
                lstOrder = mapper.readValue(file, mapper.getTypeFactory().constructCollectionType(List.class, Order.class));
                nextID=lstOrder.size();
            }
            entity.setID(nextID);
            lstOrder.add(entity);
            
            
            // Step 4: Write back the updated list to the file
            mapper.writeValue(file, lstOrder);
            
            return nextID;
        } 
        catch (Exception e) {
        e.printStackTrace();
        return -1;
        }
        
    }
    
    
    public Order Read(int Id) {
    Order order = null; // Initialize as null to differentiate between no order and a default order
    try {
        File file = new File(FILE_NAME);

        // Step 1: Check if the file exists
        if (!file.exists()) {
            System.out.println("File does not exist: " + FILE_NAME);
            return null; // Explicitly return null if file doesn't exist
        }

        // Step 2: Check if the file is empty
        if (file.length() == 0) {
            System.out.println("File is empty: " + FILE_NAME);
            return null;
        }

        // Step 3: Read the list of orders
        List<Order> lstOrder = mapper.readValue(file, 
                mapper.getTypeFactory().constructCollectionType(List.class, Order.class));

        // Step 4: Search for the order by ID
        for (Order o : lstOrder) {
            if (o.getID() == Id) {
                return o; // Return the matching order
            }
        }

        // Step 5: If no order is found, log and return null
        System.out.println("No order found with ID: " + Id);
        return null;

    } catch (Exception e) {
        e.printStackTrace(); // Log exception details for debugging
        return null; // Return null in case of exception
    }
}
    
    public List<Order> ReadAll(){
          Order order = null; // Initialize as null to differentiate between no order and a default order
    try {
        File file = new File(FILE_NAME);

        // Step 1: Check if the file exists
        if (!file.exists()) {
            System.out.println("File does not exist: " + FILE_NAME);
            return null; // Explicitly return null if file doesn't exist
        }

        // Step 2: Check if the file is empty
        if (file.length() == 0) {
            System.out.println("File is empty: " + FILE_NAME);
            return null;
        }

        // Step 3: Read the list of orders
        List<Order> lstOrder = mapper.readValue(file, 
                mapper.getTypeFactory().constructCollectionType(List.class, Order.class));
    return lstOrder;
    }catch(Exception e){
        e.printStackTrace();
        return null;
    }
    
    }
    
    public  boolean  Update(int Id,Order entity){
        return false;
    }
   
    public  boolean  Delete(int Id){
        return false;
    }
    
    
    
    
    
}
