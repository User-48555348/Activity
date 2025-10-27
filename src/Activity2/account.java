/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Activity2;

/**
 *
 * @author hp
 */
public class account {
    
private int accountnumber;  
private double balance;
 
 
 public void setaccountnumber(int AN){
 accountnumber=AN; 
 }
   
public int getaccountnumber(){
return accountnumber;
} 

public void setbalance(double B){
balance=B;
}
 
public double getbalance(){
return balance;    
}

public void deb(double Deb){     
         
if(Deb>balance || Deb <= 0){
     
System.out.println("Error");         
       
     } 
else {
     balance=getbalance()- Deb;
     }
     }
}
