
package gimang.prelim;

import java.util.Scanner;


public class GimangPrelim {

   
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
        
        System.out.print("Enter price of the Item: ");
        float inItem1 = input.nextFloat();
        
        System.out.print("Enter Quantity: ");
        int inItem2 = input.nextInt();
        
        System.out.print("Total Amount: "+(inItem1 * inItem2));
        
    }
    
}
