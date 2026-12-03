user_input = int(input("Enter a number: "));

primeCheck = 0;
count = 1

while counter<= user_input :
    if user_input % count == 0:
      primeCheck += 1  
    
    count += 1

if primeCheck == 2:
    print(user_input, "is a prime number") 
else:
    print(user_input, "is not a prime number")       


