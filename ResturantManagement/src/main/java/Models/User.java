/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

/**
 *
 * @author Moha
 */

public class User {
 
    public User() {
        
    }
    
    public User(String Name,String UserName,String Password,Role role){
        this._Name=Name;
        this._UserName=UserName;
        this._Password=Password;
        this._role=role;
    }
    private int _ID;
    private String _Name;
    private String _UserName;
    private String _Password;
    private Role _role;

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

    public String getUserName() {
        return _UserName;
    }

    public void setUserName(String UserName) {
        this._UserName = UserName;
    }

    public String getPassword() {
        return _Password;
    }

    public void setPassword(String Password) {
        this._Password = Password;
    }

    public Role getRole() {
        return _role;
    }

    public void setRole(Role role) {
        this._role = role;
    }
    
}
