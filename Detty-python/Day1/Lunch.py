count=1
store = []
index= 0
digit=0
while ( digit!=22)  : 
    number = int(input("enter any number ")) 
    if ( 1<=number<=15)  :
        store[index]=number
        index+=1
    else :
        print("invalid")

    digit=int(input("enter 22 to quit or any number to continue")) 
    for digit in range(index) :
        star= store [integer]
        for numb in range(star) :
            print("*") 














