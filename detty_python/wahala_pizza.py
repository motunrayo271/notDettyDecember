 guestNumber = input("Enter Number of guests: ")
         number = guestNumber

         pizzaSize = 0
         pricePerBox = 0
         numberOfBoxes = 0
         remaining = 0
         price = 0

            print("Enter Type of Pizza")
            print("1. Sapa Size")
            print("2. Small Money")
            print("3. Big Boys)
            print("4. Odogwu")
        
            print("Enter your Choice: ")
        	    choice = input("enter any number of your choice")

        if choice == 1 :
            pizzaSize = 4
            pricePerBox = 2500
        
        else if choice == 2 :
            pizzaSize = 6
            pricePerBox = 2900
        
        else if choice == 3 :
            pizzaSize = 8
            pricePerBox = 4000
        
        else if choice == 4 :
            pizzaSize = 12
            pricePerBox = 5200
        
        else 
            print"Invalid input"
        
        if pizzaSize != 0 

            if number % pizzaSize == 0 
                numberOfBoxes = number / pizzaSize
            
            else 
                numberOfBoxes = number / pizzaSize + 1
            

                remaining = numberOfBoxes * pizzaSize - number

                price = numberOfBoxes * pricePerBox;

                    print (numberOfBoxes) 
                
           

            print("The remaining slices would be %d\n", remaining)

          print("The total price is %d\n", price)
        
    

