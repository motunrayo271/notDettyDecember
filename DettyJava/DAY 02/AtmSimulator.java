import java.util.Scanner;

public class AtmSimulator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int balance = 1000;
        boolean runs = true;

        while (runs) {

            System.out.println("""
                    1. Deposit
                    2. Withdrawal
                    3. Check balance
                    4. Exit
                    Enter your choice:
                    """);

            int userInput = sc.nextInt();

            switch (userInput) {

                case 1 -> {
                    System.out.println("How much would you like to deposit?");
                    int deposit = sc.nextInt();

                    if (deposit > 0) {
                        balance = balance + deposit;
                        System.out.println("Deposit successful!");
                        System.out.println("New balance: " + balance);
                    } else {
                        System.out.println("Invalid amount!");
                    }
                }

                case 2 -> {
                    System.out.println("How much would you like to withdraw?");
                    int withdraw = sc.nextInt();

                    if (withdraw <= 0) {
                        System.out.println("Invalid amount!");
                    } else if (withdraw > balance) {
                        System.out.println("Insufficient balance!");
                    } else {
                        balance = balance - withdraw;
                        System.out.println("Withdrawal successful!");
                        System.out.println("New balance: " + balance);
                    }
                }

                case 3 -> {
                    System.out.println("Your current balance is: " + balance);
                }

                case 4 -> {
                    System.out.println("Thank you for using our ATM!");
                    runs = false;
                }

                default -> {
                    System.out.println("____________________________");
                }
            }
        }

        
    }
}




/* create a simple ATM 
that has  a balance of 1000
for each time the user activate 
ask the user to 
1. deposit
2. withdraw
3. check balance
it should only stop when the user choose exit
the withdrawals should not exceed the available balance*/
