const prompt =require ("prompt-sync")();

        let guestNumber = prompt("Enter Number of guests: ");
        let number = guestNumber;

        let pizzaSize = 0;
        let pricePerBox = 0;
        let numberOfBoxes = 0;
        let remaining = 0;
        let price = 0;

            console.log("Enter Type of Pizza");
            console.log("1. Sapa Size");
            console.log("2. Small Money");
            console.log("3. Big Boys);
            console.log("4. Odogwu");
        
            console.log("Enter your Choice: ");
        	let choice = input.nextInt();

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
                
           

            console.log("The remaining slices would be %d\n", remaining);

           console.log("The total price is %d\n", price);
        }
    }
}
