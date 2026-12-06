public class Duplicate{

    public static int[] duplicateNumbers(int[] numbers){
      int appearTwice = 2;

      for(int index = 0; index < numbers.length; index++){
          if(numbers[index] == appearTwice){
              System.out.println(index);
            }   
        }
        return null;

    }

}
