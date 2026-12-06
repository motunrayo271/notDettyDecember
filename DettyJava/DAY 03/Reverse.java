import java.util.Arrays;

public class Reverse{

	public static void main(String[] args) {

      int[] numbers = {1 , 2 ,3 , 4 , 5};
      //System.out.println(Arrays.toString(reverseArray(numbers)));
      System.out.println(Arrays.toString(reverseArraySecond(numbers)));

	}


  public static int[] reverseArray(int[] array) {
      int[] newArray = new int[array.length];

      for (int count = 0; count < array.length; count++) {
          newArray[count] = array[array.length - 1 - count];
      }

        return newArray;
  
  }



  public static int[] reverseArraySecond(int[] array) {

      for (int count = 0; count < array.length / 2; count++) {
          int temp = array[count];
          array[count] = array[array.length - 1 - count];
          array[array.length - 1 - count] = temp;
      }

        return array;
  
  }

}
