//the fibonacci series start with 0
//to get the next we add the previous with the current 
// 0, 1, 1, 2, 3, 5, 8, 13	


public class FibonnaciSeries{

	public static void main(String[] args){

  int currentNumber = 0;
	int nextNumber = 1;

  while(nextNumber <= 100){

      System.out.println(currentNumber);
       int nextSeries = currentNumber + nextNumber;

          currentNumber = nextNumber;
          nextNumber = nextSeries;
		    
      }      
	  }


	}



