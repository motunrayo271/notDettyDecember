console.log(countFiveLetters("I came from spain and going to Ijebu"));


    function countFiveLetters(sentence) {
      let counter = 0;
      let index = 0;

        for (let count = 0; count < sentence.length; count++) {

            if (sentence.charAt(count) != ' ') {
                index++;
            } 

            if (sentence.charAt(count) == ' ' || count == sentence.length - 1){
                if (index == 5) {
                  counter++;
                }
                index = 0;
            }
        }

          return counter;

    }


