import java.util.Scanner;
public class NumberGuessGame{

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);   
        int secretNumber = 17;
        for(int index = 0; index <= secretNumber; index++ ){

          System.out.print("Enter a guess number: ");
          int userInput = sc.nextInt();
            if(userInput == secretNumber){
             System.out.println("Guessed secret number right");
              break;
          }
            else if(userInput > secretNumber){
              System.out.println("Guess is too high");
          }
            else {
             System.out.println("Guess is too low"); 
         } 

            
        }




    }
}




//create a condition that takes in a number as a secret number
//the secret number should be fixed in the code 
//the user as to keep guessing the number till they get it right
// if the guess is too high : it shows too high
// if the guess is too low: it shows too low
// to the fixed number.
