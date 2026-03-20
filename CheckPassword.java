
import java.util.Scanner;

public class CheckPassword {
   public static void main(String[] args) {
     int orinalpass = 1234;
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the password :");
        int password = sc.nextInt();
        
        // if condition / statement
        if(password == orinalpass){
            System.out.print("your Account is Open");
         }else {
            System.out.print("Password is Wrong!");
        }
   } 
}
