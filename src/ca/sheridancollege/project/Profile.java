/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project;

/**
 *
 * @author Adam
 */
public class Profile extends Player {
    
    private double balance;
    
    public Profile(String name) {
        super(name);
        balance = 500.00;
    }  
    
    public void setBalance(double balance) {
        this.balance = balance;
    }
    public double getBalance() {
        return balance;
    }
    
    @Override
    public void play() {
        
    }   
}
