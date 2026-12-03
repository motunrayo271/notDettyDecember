const prompt = require ("prompt-sync")();

        let balance = 1000;
        let running = true;

        while (running) {

            console.log("""
                    1. Deposit
                    2. Withdrawal
                    3. Check balance
                    4. Exit
                    Enter your choice:
                    """);

            let userInput = prompt("Enter any number of your choice");

            switch (userInput) {

                case 1 -> { 
                   console.log("How much would you like to deposit?");
                    let deposit = sc.nextInt();

                    if (deposit > 0) {
                        balance = balance + deposit;
                        console.log("Deposit successful!");
                        console.log("New balance: " + balance);
                    } else {
                         console.log("Invalid amount!");
                    }
                }

                case 2 -> {
                   console.log("How much would you like to withdraw?");
                    let withdraw = sc.nextInt();

                    if (withdraw <= 0) {
                        console.log("Invalid amount!");
                    } else if (withdraw > balance) {
                        console.log("Insufficient balance!");
                    } else {
                        balance = balance - withdraw;
                       console.log("Withdrawal successful!");
                        ("New balance: " + balance);
                    }
                }

                case 3 -> {
                    console.log("Your current balance is: " + balance);
                }

                case 4 -> {
                    console.log("Thank you for using our ATM!");
                    running = false;
                }

                default -> {
                   console.log("____________________________");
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
