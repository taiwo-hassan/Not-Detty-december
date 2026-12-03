digit =int(input("enter number to check primes  "))
count=2
check=0
while(count < digit)  : 
    if (digit % count !=0) :
        inner=2
        incheck=0
        while (inner< count) :
                if (count % inner!=0) : {  }
                else :
                    incheck+=1
                inner+=1
        if (incheck==0) :
                print("prime number between number \n ",count)
    else :
         check+=1
    count+=1
if (check==0) :
    print("it is a prime")
else:
    print("it is not a prime")

