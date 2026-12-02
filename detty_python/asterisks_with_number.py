result = ""
while True:
    number = int(input("Enter number 1 to 15 (22 to stop): "))
    if number == 22:
        break
    if number < 1 or number > 15:
        print("Invalid number")
        continue    
    asterisks = ""
    for num in range(number):
        asterisks = asterisks + "*"
    result = result + asterisks + "\n"
print(result)
