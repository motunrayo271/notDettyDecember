
let numbers = [1 , 2 ,3 , 4 , 5];
      console.log((reverseArraySecond(numbers)));



function reverseArraySecond(array) {

      for (let count = 0; count < array.length / 2; count++) {
          let temp = array[count];
          array[count] = array[array.length - 1 - count];
          array[array.length - 1 - count] = temp;
      }

        return array;
    }
