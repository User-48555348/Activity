/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package activity1;

/**
 *
 * @author hp
 */
public class PCSpecs {
     private String brand;
    private String proccesor;    
    private double ramsize;

    
        public void setbrand(String Brand){
        brand=Brand;
        }
         
         
        public String getbrand(){
        return brand; 
        }
         
        public void setproccesor(String Proccesor){
        proccesor=Proccesor;
        }
        
        public String getproccesor(){
        return proccesor;
        }
        
        public void setramsize(double Ramsize){
        ramsize=Ramsize; 
        }
        
        public double getramsize(){
        return ramsize;
        }
        
        public void upgraderam(double upgram){
        ramsize=getramsize()+upgram;
        }
    
}
