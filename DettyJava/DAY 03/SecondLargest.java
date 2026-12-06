public class SecondLargest{

	public static void main(String[] args){
          int[] numbers = {9 , 3 , 10};
          System.out.println(secondLargestArray(numbers));

	}


    public static int secondLargestArray(int[] array) {
        
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for (int count = 0; count < array.length; count++) {
            if (array[count] > largest) {
                secondLargest = largest;
                largest = array[count];
            }

            else if (array[count] > secondLargest && array[count] < largest) {
                  secondLargest = array[count];
            }
        }


        return secondLargest;
    }

}
