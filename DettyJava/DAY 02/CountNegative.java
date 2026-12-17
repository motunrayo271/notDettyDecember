public class NumberPosition{

    public static void main (String[] args){

    int[] numbers = {-2, -3, -7, 6, 8, -4, -5, 5};
    int result = negativeNumbers(numbers);
        System.out.println(result);

    }


    public static int negativeNumbers(int[] numbers){
          
      int count = 0;
      for(int index = 0; index < numbers.length; index++){
          if(numbers[index] < 0){
            count++;
      }

      
      }
        return count;

      }
    }


/* create a method that takes in array of numbers
check for the numbers that if divided by 2 is not equql to zero
then count them 
print out the numbers*/
