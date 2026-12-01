
import java.util.Scanner;
public class ConvertString{

    public static void main(String[] args){
      Scanner scanner = new Scanner(System.in);
      System.out.print("Enter a sentence: ");
      String text = scanner.nextLine();
    //  System.out.println((char((int)text.charAt(0)+32)); 

                                                                                                    System.out.println(toUpperCase(text));
    }
        public static String toUpperCase(String text){
          String upperText = "";

            for(int index = 0; index < text.length(); index++){
              char letter = text.charAt(index);

              if((int)letter  >= 97 && (int)letter<= 122){
                int calculate = (int)letter - 32;

                  upperText +=(char) calculate;       
            }     else{
                  upperText +=letter; 
          }
       } 
      return upperText;
  }
        


}


/*collect input from user
then your string method
that takes in the string
loop through the sentence one by one 

check for the ASCII value of each character 
if within the ASCII values of lower letters
convert to upper letters by subtracting 32 from it
store the converted string to variable 
print out the variable*/
