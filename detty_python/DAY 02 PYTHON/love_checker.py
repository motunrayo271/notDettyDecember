
first_user_input = int(input("Enter the number of petals that he got: "))

second_user_input = int(input("Enter the number of petals that she got: "))

first_result = 0
second_result = 0

if first_user_input % 2 == 0:
    first_result = 1

if second_user_input % 2 == 0:
    second_result = 1

if first_result == second_result:
    print("Both are in love")

else:
    print("Both are not in love")



