def calculate (number)  :

    if (number < 50)  :
        payment= number*160+5000
        return payment
    elif (50<=number<=59 )  :
        payment= number*200+5000
        return payment
    elif (60 <= number<= 69 )  :
        payment= number*250+5000
        return payment
    elif (number>=70)  :
        payment= number*500+5000
        return payment
    else : 
        return 0



name=int(input("enter"))
goal=calculate(name)
print(goal)

