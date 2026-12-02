
const prompt = require ("prompt-sync")();

    let text = prompt("Enter a sentence: ");

   let upperText = "";

            for(let index = 0; index < text.length; index++){
              let letter = text.charCodeAt(index);

                if(letter >= 97 && letter <= 122){
                    let calculate = Math.floor(letter - 32);

                     upperText +=String.fromCharCode(calculate);       
                }       else{
                    upperText +=String.fromCharCode(letter); 
          }
       } 
console.log(upperText);
  
        


/*#collect input from user
then your string method
that takes in the string
loop through the sentence one by one 

check for the ASCII value of each character 
if within the ASCII values of lower letters
convert to upper letters by subtracting 32 from it
store the converted string to variable 
print out the variable*/
