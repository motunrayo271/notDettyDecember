
import java.util.Scanner;
public class ReadNumber{
  static Scanner scanner = new Scanner(System.in);


    public static void main(String[] args){
          int[] array = new int[10];
          int[] result = numberAsterisks(array);
           
      for(int count = 0; count < result.length; count++){
          System.out.print(result[count] + " ");
                
       }
        System.out.println();
          asteriks(result);
      }
    
   
    public static int[] numberAsterisks(int[] numbers){
          String asterisks = "";

     
         int lengthOfArray = numbers.length;

     // {1,2,3,4,5,6,7,8,9}

        for(int index = 0; index < lengthOfArray; index++){

        
            System.out.print("Enter number between 1 - 15: ");
                int userInput = scanner.nextInt();    
                

            if(userInput > 15 && userInput != 22 ){
                System.out.println("invalid number");
            }
            else if(userInput == 22){
                break;
            }
            

          numbers[index] = userInput;
      }
          lengthOfArray ++;

        return numbers;

  }


  
  public static void asteriks(int[] number){
      for(int index = 0; index < number.length; index++){
          for(int count1 = 1; count1 <= number[index]; count1++){

            System.out.print("*");  
         }
      System.out.println();             
      
    }

  }


}
/* create a function that takes in an array
and print out the asterisks
then call your function in the main method*/






/* collect input from user
it should collect numbers between 1 to 15 
it should stop collecting inputs only when the user enters 22
after collecting 
it should display same number of adjacent asterisk
display the asterisks after you have collected all inputs from user*/

