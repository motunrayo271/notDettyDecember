public class NumberPosition{

    public static void main (String[] args){
      int[] arrays = {2, 3, 5, 7, 6, 8, 80};
      int[] result = equivalentCollection(arrays);
          System.out.println(result);

    }


public static int  equivalentCollection(int[] numbers){

      for(int index = 0; index < numbers.length; index++){
          if(numbers[index] % 2 == 0){
            return true;
            }
            else{
            return false;
            }
            return numbers[index];
        }
    }
}


