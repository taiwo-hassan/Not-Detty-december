def  Max ( digit) :
    large=0
    large2=0
    length= len(digit)
    for count in range (length) :
            if (count==0)  :
                     large = digit[count]
            if (large <digit[count]) :
                    large = digit[count]
    for count in range(length) :
            if (count==0)  :
                    large2=digit[count]
    
            if (large2 <digit[count] and  digit[count]!=large) :
            
                       large2 = digit[count]


            return  large2



result=[]
for count in range(5) : 
    enter =  int (input("enter number : " ) )
    result.append(enter)
me = Max(result) 
print("Second largest is " + me)









