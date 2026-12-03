/* create a function
that takes in number of petals of each flower
give back true if one of them has an odd
and the other has an even
and false if not*/


const prompt = require ("prompt-sync")();
      
      let firstUserInput = prompt("Enter the number of petals that he got: ");

       let secondUserInput = prompt("Enter the number of petals that she got: ");

            let loveResult = loveChecker(firstUserInput,secondUserInput);

                if (loveResult == true) {
              console.log("Both are in love");
                }

                else{
                console.log("Both are NOT in love");
                }
                
                



      function loveChecker(firstUserInput, secondUserInput) {

      let firstResult = 0;
      let secondResult = 0;

          if (firstUserInput % 2 == 0) {
          firstResult = 1;
          }

          if (secondUserInput % 2 == 0) {
          secondResult = 1;
          }


          if ( firstResult == secondResult ) {
             
             return false;
             }

             else {
             return true;
                }
            }
        
