import random
number=36_000_000
array=[2,3,4,5,6,7,8,9,10,11,12]
number2=0
number3=0
number4=0
number5=0
number6=0
number7=0
number8=0
number9=0
number10=0
number11=0
number12=0
first_die=0
second_roll=0
for digit in range(number) :
    for count in range(1,3) :
        roll=random.randrange(1,7)
        if(count==1) :
            first_die=roll
        elif(count==2) :
            second_roll=roll
        sum_= first_die + second_roll
    for number in range(11) :
            match(number) :
                case 0 : 
                        if ( array[number] == sum_ ) : 
                                number2+=1
                                break
                case 1: 
                        if ( array[number] == sum_ ) : 
                                number3+=1
                                break
                case 2: 
                        if ( array[number] == sum_ ) : 
                                number4+=1
                                break
                case 3:
                        if ( array[number] == sum_ ) : 
                                number5+=1   
                                break
                case 4 : 
                        if ( array[number] == sum_ ) : 
                                number6+=1
                                break
                case 5 : 
                        if ( array[number] == sum_ ) : 
                                number7+=1  
                                break
                case 6: 
                        if ( array[number] == sum_ ) : 
                                number8+=1
                                break
                case 7 : 
                        if ( array[number] == sum_ ) : 
                                number9+=1
                                break
                case 8 :
                        if ( array[number] == sum_ ) : 
                                number10+=1
                                break
                case 9 :
                        if ( array[number] == sum_ ) : 
                                number11+=1
                                break
                case 10 : 
                        if ( array[number] == sum_ ) : 
                                number12+=1 
                                break
                                
                        
print(f'''=============================================================
Sum of the two dice              Number of time encountered
      2                                 {number2}
      
      3                                 {number3}
      
      4                                 {number4}
      
      5                                 {number5}
      
      6                                 {number6}
      
      7                                 {number7}
      
      8                                 {number8}
      
      9                                 {number9}
      
      10                                {number10}
      
      11                                {number11}
      
      12                                {number12}
      
=============================================================      
      ''')                        
