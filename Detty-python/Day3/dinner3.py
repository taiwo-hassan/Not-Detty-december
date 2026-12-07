length =int(input("how many numbers do you want to enter "))
reverse=[]
for counter in range (length) : 
    number = int(input ("Enter numbers "))
    reverse.append(number)
if (length % 2 ==0) :
  for count in range ( length//2) : 
     last=reverse[length-1-count]
     first=reverse[count]
     reverse[count]=last
     reverse[length-1-count]= first


  print (reverse)
else :
 stationary = length//2 + 1
 for count in range ( length//2) : 
    
     last=reverse[length-1-count]
     first=reverse[count]
     if (last == reverse[stationary] or first==reverse[stationary]) :
                continue
     reverse[count]=last
     reverse[length-1-count]= first


 print (reverse)



