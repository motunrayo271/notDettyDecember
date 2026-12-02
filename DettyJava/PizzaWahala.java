import java.util.Scanner;

public class PizzaWahala {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter Number of guests: ");
        int number = input.nextInt();

        int pizzaSize = 0;
        int pricePerBox = 0;
        int numberOfBoxes = 0;
        int remaining = 0;
        int price = 0;

        System.out.println("Enter Type of Pizza");
        System.out.println("1. Sapa Size");
        System.out.println("2. Small Money");
        System.out.println("3. Big Boys);
        System.out.print("4. Odogwu");
        
        System.out.print("Enter your Choice: ");
        	int choice = input.nextInt();

        if (choice == 1) {
            pizzaSize = 4;
            pricePerBox = 2500;
        }
        else if (choice == 2) {
            pizzaSize = 6;
            pricePerBox = 2900;
        }
        else if (choice == 3) {
            pizzaSize = 8;
            pricePerBox = 4000;
        }
        else if (choice == 4) {
            pizzaSize = 12;
            pricePerBox = 5200;
        }
        else {
            System.out.println("Invalid input");
        }

        if (pizzaSize != 0) {

            if (number % pizzaSize == 0) {
                numberOfBoxes = number / pizzaSize;
            }
            else {
                numberOfBoxes = (number / pizzaSize) + 1;
            }

            remaining = (numberOfBoxes * pizzaSize) - number;

            price = numberOfBoxes * pricePerBox;

            System.out.println(numberOfBoxes );
                
           

            System.out.printf("The remaining slices would be %d\n", remaining);

            System.out.printf("The total price is %d\n", price);
        }
    }
}
