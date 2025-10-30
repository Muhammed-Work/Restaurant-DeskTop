/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.resturantmanagement;

import BusnessLogic.ClsMeal;
import BusnessLogic.ClsOrder;
import BusnessLogic.ClsUser;
import BusnessLogic.CrudRepository;
import Models.Meal;
import Models.Order;
import Models.Role;
import Models.User;
import java.util.ArrayList;
import java.util.List;
import Views.*;
import javax.swing.JFrame;
/**
 *
 * @author Moha
 */
public class ResturantManagement {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        CrudRepository m=new ClsMeal();
        Meal m1=new Meal("Knafa",20,30);
        Meal m2=new Meal("A",10,30);
        Meal m3=new Meal("AA",20,30);

        m.Create(m1);
        m.Create(m2);
        m.Create(m3);
        m2.setName("koko");
       m.Update(m2.getID(), m2);
       
       Meal ma=new Meal();
       Meal mb=new Meal();
       ma = (Meal) m.Read(1);
       mb=(Meal)m.Read(10);
       
       if(mb != null){
           System.out.println("Mb is null");
       }
       else{
        System.out.println("Mb is not null");
       }
        List<Meal> lstMeal=new ArrayList<>();
        lstMeal=m.ReadAll();
        
        for(int i=0;i<lstMeal.size();i++){
            System.out.println(lstMeal.get(i).getID()+ "  " +lstMeal.get(i).getName()+"  "+lstMeal.get(i).getOfferNumber()+"  "+lstMeal.get(i).getPrice());
            
        }
                CrudRepository clsUser=new ClsUser();
        User u1=new User("Kamel", "kamel@gmail", "123", Role.CUSTOMER);
        User u2=new User("Ahmed", "A@gmail", "2", Role.EMPLOYEE);
        User u3=new User("Kahled", "Kahled@gmail", "1333", Role.CUSTOMER);
        User u4=new User("Gamil", "G@gmail", "321", Role.CUSTOMER);
        clsUser.Create(u1);
        clsUser.Create(u2);
        clsUser.Create(u3);
        clsUser.Create(u4);

        User ux=new User();
        ux=(User)clsUser.Read(u1.getID());
        
        List<User> lstUser=new ArrayList<>();
          u4.setUserName("Gamil@gmail.com");
        clsUser.Update(u4.getID(), u4);
        lstUser=clsUser.ReadAll();
      
        for (User user : lstUser) {
            System.out.println(user.getID()+"  "+user.getName()+" "+user.getUserName()+"  "+user.getPassword()+" "+user
            .getRole().toString());
        }
        
        System.out.println("learn ");
        
        Order order=new Order();
        order.setCustomerID(u3.getID());
        order.setLstMeals(lstMeal);
        float totPrice=order.CalculateTotalPrice();
        order.setTotalPrice(totPrice);
        
        Order order1=new Order();
        order1.setCustomerID(u2.getID());
        order1.setLstMeals(lstMeal);
        totPrice=order1.CalculateTotalPrice();
        order1.setTotalPrice(totPrice);
        
        
          Order order2=new Order();
        order2.setCustomerID(u1.getID());
        order2.setLstMeals(lstMeal);
        totPrice=order2.CalculateTotalPrice();
        order2.setTotalPrice(totPrice);
        
        List<Order> lstOrder;
        ClsOrder clsOrder=new ClsOrder();
        
        clsOrder.Create(order);
        clsOrder.Create(order1);
        clsOrder.Create(order2);

        
        order=clsOrder.Read(0);
        
        lstOrder=clsOrder.ReadAll();
        
        for(Order o: lstOrder){
            System.out.println(o.getCustomerID());
        }
        System.out.println(order.getTotalPrice());
        
        
// Create the JFrame
        JFrame frame = new JFrame("Restaurant Menu");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 800); // Set the size of the window
        frame.setLocationRelativeTo(null); // Center the window on the screen

        // Add the Menue panel to the JFrame
        MenueTest menuPanel = new MenueTest();
        Dashboard d=new Dashboard();
        frame.add(d);

        // Make the frame visible
        frame.setVisible(true);
    }
}
