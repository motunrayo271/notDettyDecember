import java.util.Arrays;

public class SplitString{

      public static void main(String[] args){
          System.out.println(Arrays.toString(splitWords("I Love Programming")));

      }



      public static String[] splitWords(String sentence){

        String text = "";
        
          
          int count = 0;
          int countTwo = 0;
          for(int index = 0; index < sentence.length(); index++){

              if(sentence.charAt(index) != ' '){
                text += sentence.charAt(index);

              }
              if (sentence.charAt(index) == ' ' || index == sentence.length() - 1) {
                    countTwo++;
                    text = "";
                }

          }

        String[] currentWord = new String[countTwo];


       int counter = 0;
          for(int index = 0; index < sentence.length(); index++){

              if(sentence.charAt(index) != ' '){
                text += sentence.charAt(index);

              }
              if (sentence.charAt(index) == ' ' || index == sentence.length() - 1) {
               currentWord[counter] = text; 
              text = "";
                counter++;
                }

          }

          return currentWord;
      }
}

















/* create a function
that takes in a sentence
move through the sentence using a loop
that if it meets a space 
it stops and store it in an array 
then continue till it meets another space*/
























