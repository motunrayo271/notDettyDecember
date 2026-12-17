
def negativeNumbers(numbers):

    count = 0
    for num in numbers:
        if(num < 0):
            count+= 1

    return count



numbers = [-2, -3, -7, 6, 8, -4, -5, 5]
result = negativeNumbers(numbers)
print(result)


 
