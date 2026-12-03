/*write a program that uses a loop to check ,
if number collected is prime number or not
 then let it print all prime numbers between 1 and the given number*/

const prompt = require ("prompt-sync")();
let userInput = prompt("Enter a number: ");

          let primeCheck = 0;

        
          for (let count = 1; count<=userInput; count++) {
            primeCheck = 0;

              for (let counter = 1; counter<= count; counter++) {


                if (count % counter == 0) {
                    primeCheck += 1;
                    }
        
                    }
              if (primeCheck == 2) {
            console.log(count);
              }
}


