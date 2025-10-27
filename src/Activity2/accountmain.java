/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Activity2;
import java.util.Scanner;
/**
 *
 * @author hp
 */
public class accountmain {
  public static void main(String[] args) {
        
    
 Scanner input=new Scanner(System.in);   
 account acc=new account();
 
 acc.setaccountnumber(1);
    
    
 System.out.println("Account number : "+acc.getaccountnumber());
        
        
 acc.setbalance(5000);

 System.out.println("Balance: "+acc.getbalance());
 System.out.println(" how much money you want");
 
 double deb=input.nextDouble();
        
 acc.deb(deb);
 
 System.out.println("your balance is:"+acc.getbalance());
  
         
    }
}  
    
    
    
    

