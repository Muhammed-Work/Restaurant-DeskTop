/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Moha
 */
public class Order {
    public  Order(){
    LstMeals=new ArrayList<>();
    }
    
    private  int ID;
    private int  CustomerID;
    private float TotalPrice;
    private List<Meal> LstMeals;
    private Status state;

    public Status getState() {
        return state;
    }

    public void setState(Status state) {
        this.state = state;
    }
    public int getID() {
        return ID;
    }
    public void setID(int ID) {
        this.ID = ID;
    }

    public int getCustomerID() {
        return CustomerID;
    }

    public void setCustomerID(int CustomerID) {
        this.CustomerID = CustomerID;
    }

    public float getTotalPrice() {
        return TotalPrice;
    }

    public void setTotalPrice(float TotalPrice) {
        this.TotalPrice = TotalPrice;
    }

    public List<Meal> getLstMeals() {
        return LstMeals;
    }

    public void setLstMeals(List<Meal> _LstMeals) {
        Meal m;
        for (Meal item : _LstMeals){
            m=new Meal(item.getName(), item.getOfferNumber(), item.getPrice());
            m.setID(item.getID());
            this.LstMeals.add(m);
        }
        
    }
    
        public float CalculateTotalPrice(){
            float sum=0;
           for (Meal meal : this.LstMeals) {
               sum+=meal.getPrice()*meal.getOfferNumber();
                            }
           return sum;
        }
}
