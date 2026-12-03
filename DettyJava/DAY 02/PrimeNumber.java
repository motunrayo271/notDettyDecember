
import java.util.Scanner;
public class PrimeNumber{

    public static void main(String[] arg){
    Scanner sc = new Scanner(System.in);
          System.out.print("Enter a number: ");
          int userInput = sc.nextInt();
          int primeCheck = 0;

        
          for (int count = 1; count<=userInput; count++) {
            primeCheck = 0;
              for (int counter = 1; counter<= count; counter++) {
                if (count % counter == 0) {
                    primeCheck += 1;
                    }
        
                    }
              if (primeCheck == 2) {
              System.out.println(count);
              }


      }     
    }
}
/*write a program that uses a loop to check ,
if number collected is a prime number or not
 then let it print all prime numbers between 1 and the given number*/
