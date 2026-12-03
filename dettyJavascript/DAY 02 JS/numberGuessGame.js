const prompt = require("prompt-sync")(); 
  
        let secretNumber = 17;
        for(let index = 0; index < secretNumber; index++ ){

          let userInput = prompt("Enter a guess number");
            if(userInput == secretNumber){
             console.log("Guessed secret number right");
              break;
          }
            else if(userInput > secretNumber){
             console.log("Guess is too high");
          }
            else {
             console.log("Guess is too low"); 
         } 

            
        }




//create a condition that takes in a number as a secret number
//the secret number should be fixed in the code 
//the user as to keep guessing the number till they get it right
// if the guess is too high : it shows too high
// if the guess is too low: it shows too low
// to the fixed number.
