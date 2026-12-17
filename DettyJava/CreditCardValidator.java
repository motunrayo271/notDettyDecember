 import java.util.Scanner;
    public class CreditCardValidator{
      static Scanner input = new Scanner(System.in);
         public static void main(String[] args){
             cards();
              System.out.println(cardLengthValidation(2563456879678));          
    }
     public static void cards(){
        String typesOfCards = """
          CARDS
          1 -> Visa Card
          2 -> Master Card
          3 -> American Express Cards
          4 -> Discover Cards
          0 -> Exit
          """;
            System.out.println(typesOfCards);
            long typesOfCard = input.nextLong();
            switch(typesOfCard){
                case 1 -> System.out.println("Hello, Kindly Enter Card details to verify");
                case 2 -> System.out.println("Hello, Kindly Enter Card details to verify");
                case 3 -> System.out.println("Hello, Kindly Enter Card details to verify");
                case 4 -> System.out.println("Hello, Kindly Enter Card details to verify");
                case 0 -> System.out.println("exit");
            
    }
  }

      public static boolean cardLengthValidation(long typeOfCard){
        int count = 0;
        while(typeOfCard > 0){
          count++;
          typeOfCard = typeOfCard / 10;
      }
        if(count >= 13 || count <= 16){
          return true;  
    }   else {
          return false;
    }
  }

    int output = 0;
    public static boolean cardValidation(long typeOfCard){
          int numberPosition = 0; 
          while(typeOfCard > 0){
            int digit = (int) typeOfCard % 10;

            if(numberPosition % 2 == 0){
              digit *= 2;


      
        }
    }
  }
}
