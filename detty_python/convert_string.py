word =input("Enter a sentence: ") 


def to_uppercase(userInput):
    word = ""

    for character in userInput:
    
        if  'a' <= character <= 'z':
            word = word + chr(ord(character) - 32)
    
        else:
            word = word + character
    
    return word
print(to_uppercase(word))




#collect input from user
#then your string method
#that takes in the string
#loop through the sentence one by one 

#check for the ASCII value of each character 
#if within the ASCII values of lower letters
#convert to upper letters by subtracting 32 from it
#store the converted string to variable 
#print out the variable
