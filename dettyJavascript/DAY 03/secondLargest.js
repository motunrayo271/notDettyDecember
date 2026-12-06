    let numbers = [9 , 3 , 10];
	console.log(secondLargestArray(numbers));

	

   function secondLargestArray(array) {
        
        let largest = -Infinity;
        let secondLargest = -Infinity;
        for (let count = 0; count < array.length; count++) {
            if (array[count] > largest) {
                secondLargest = largest;
                largest = array[count];
            }

            else if (array[count] > secondLargest && array[count] < largest) {
                  secondLargest = array[count];
            }
        }


        return secondLargest;
    }


