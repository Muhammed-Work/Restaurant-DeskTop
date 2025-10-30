/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

/**
 *
 * @author Moha
 */
public class Meal {
    public Meal(String name ,int offernumber, float price){
        this._Name=name;
        this._OfferNumber=offernumber;
        this._Price=price;
    }
     public Meal(){
     
     }
    
    private int _ID;
    private String _Name;
    private int _OfferNumber;
    private  float _Price;

    public int getID() {
        return _ID;
    }

    public void setID(int ID) {
        this._ID = ID;
    }

    public String getName() {
        return _Name;
    }

    public void setName(String Name) {
        this._Name = Name;
    }

    public int getOfferNumber() {
        return _OfferNumber;
    }

    public void setOfferNumber(int OfferNumber) {
        this._OfferNumber = OfferNumber;
    }

    public float getPrice() {
        return _Price;
    }

    public void setPrice(float price) {
        this._Price = price;
    }
    
}
