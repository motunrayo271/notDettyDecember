# create a function
# it should take in collection of  numbers
## return a calculation that contains

def number_collection(numbers):
    result = []
    for digit in numbers:
        if digit % 2 == 0:
           result.append(True)
        else :
            result.append(False)  
    return result

print (number_collection([2, 3, 5, 7, 80, 89, 45]))


