current_number = 0
next_number = 1

while next_number <= 100:

    
    next_series = current_number + next_number

    current_number = next_number
    next_number = next_series

    print(current_number)

