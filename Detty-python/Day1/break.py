def  Break1  (word) :
 
    count=0;
    sentence =" ";
    for letter in word:
        count+=1
        digit = ord(letter) - 32 
        sentence += char(digit) + " "; 
    return sentence



name = input("enter word")
result=Break1(name) 
print(result)
