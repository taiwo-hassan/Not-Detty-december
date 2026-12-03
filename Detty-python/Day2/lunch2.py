
digit =int(input("enter number to guess"))
secretNumber=7
while(digit!=7) :
    
    if(digit > secretNumber) :
        digit = int(input("You are almost there\n the number you entered is greater ") )
        

    elif(digit < secretNumber) :  
                digit = int(input("You are almost there\n the number you entered is lower "))
       


if (digit==secretNumber)   : 
        print("Congratulations \n you guessed right.")









