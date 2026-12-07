def removeDuplicateIn  ( array  ) :    
    length=len(array)
    newarray=[]
    for count in range(length) : 
           result = array[count]
           
           if result  not in  newarray : 
                newarray.append(result)
           
    return newarray



digit= [2,4,4,4,5]
   
    
result= removeDuplicateIn(digit)
print(result)
print (result , end= " ")





