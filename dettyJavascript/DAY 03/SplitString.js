String[] splitWords(String sentence){

        let text = "";
        
          
          let count = 0;
          let countTwo = 0;
          for(let index = 0; index < sentence.length(); index++){

              if(sentence.charAt(index) != ' '){
                text += sentence.charAt(index);

              }
              if (sentence.charAt(index) == ' ' || index == sentence.length() - 1) {
                    countTwo++;
                    text = "";
                }

          }
