/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;


public class Reports {
 private int ID;
 private int NumberOfOrder;
 private String BestMeal;
 private float DailyMoney;
 private int BestCustomerID;

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public int getNumberOfOrder() {
        return NumberOfOrder;
    }

    public void setNumberOfOrder(int NumberOfOrder) {
        this.NumberOfOrder = NumberOfOrder;
    }

    public String getBestMeal() {
        return BestMeal;
    }

    public void setBestMeal(String BestMeal) {
        this.BestMeal = BestMeal;
    }

    public float getDailyMoney() {
        return DailyMoney;
    }

    public void setDailyMoney(float DailyMoney) {
        this.DailyMoney = DailyMoney;
    }

    public int getBestCustomerID() {
        return BestCustomerID;
    }

    public void setBestCustomerID(int BestCustomerID) {
        this.BestCustomerID = BestCustomerID;
    }
}
