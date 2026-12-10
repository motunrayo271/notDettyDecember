const prompt = require("prompt-sync")();


let userInput = Number(prompt("Enter any number"));

let output = 0;
let sum = 0;
while(userInput > 0){
     let digit =  userInput % 10;
        sum += digit;
        userInput = Math.floor(userInput / 10);
    }
    if(sum < 10){
        console.log(sum);
        }

    else{
    while(sum > 0){
        let digit2 = sum % 10;
            output += digit2;
            sum = Math.floor(sum / 10);
            console.log(output);
        }    
}
