//Patience Masina 
//NCE/SCI/186/23

import java.util.Scanner;
//kulola kuti ogwilitsa ntchito ayankhe mafunso 
public class Averagecalculator {
// dzina la class
      public static void main(String[]args)
//poyambila pa code ya java
      {
        
        Scanner input = new Scanner(System.in);
//chilolezo kuti program iziwerenga chilichonse chochokela kwa ogwilitsa ntchito
        System.out.print("Enter first number:");
//ogwilitsa chintchito amafunsidwa kuti aike nambala yoyamba
        double  num1 = input.nextDouble();
//nambala yotulutsidwa ikhala yama decimal
        
        System.out.print("Enter second number:");
        double num2 = input.nextDouble();
        
        System.out.print("Enter third number:");
        double num3 = input.nextDouble();
        
        System.out.print("Enter fourth number:");
        double num4 = input.nextDouble();
        
        double  average =(num1+ num2 + num3 + num4)/4;
        //ibweletsa averege yamanambala olowetsedwa ndi user
        
        System.out.println("The average is:"+ average);
        //zotsatila zomwe zimabwela ogwilitsa ntchito akayika manambala 
       
       input.close(); 
       //pamapeto pa code ya java
    }
    
}