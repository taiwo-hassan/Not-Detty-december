def petal ( digit, number) : 
    even=0
    even2=0
    odd1=0
    odd2=0
    if (digit % 2 == 0 ) :
        even=digit
    else :
        odd1=digit

    if (number% 2 == 0 ) :
        even2=number
    else :
         odd2=number
    if(digit==even and number== odd2)  :
        return True
    elif (digit==odd1 and number== even2) :
            return True
    else :
        return False




numbe= int(input("enter number"))
digi= int(input("enter digit"))
print(petal( digi, numbe))
