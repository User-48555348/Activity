/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package activity1;
import java.util.Scanner;
/**
 *
 * @author hp
 */
public class PCSpecsmain {
    public static void main(String[] args) {
        
      Scanner input = new Scanner(System.in);    
          
      PCSpecs x = new PCSpecs();    
          
        System.out.println("enter your brand name");
        String brand=input.nextLine();
        
        System.out.println("enter  your  proccesor");
        String processor=input.nextLine();
        
        System.out.println("enter your ramsize");
        int ramsize=input.nextInt();
        
        x.setbrand(brand);
        x.setproccesor(processor);
        x.setramsize(ramsize);
        
        System.out.println("your brand is"+x.getbrand());
        System.out.println("your proccesor is"+x.getproccesor());
        System.out.println("your ram size is"+x.getramsize());
        
        
        System.out.println("Do you want to upgrade the RAM? If yes, type 1; if not, type 0.");
        int num =input.nextInt();
        if(num == 1){
                 System.out.println("how many gega you want to upgrade");
       double upgram= input.nextInt();
          x.upgraderam(upgram);
        System.out.println("Now your ram are upgrade : "+x.getramsize());
        }
        if(num == 2){
            System.out.println("Finished");
        }    
 
    
    }
    
}
