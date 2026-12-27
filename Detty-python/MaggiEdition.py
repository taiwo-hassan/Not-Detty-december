#collect input from user to know where the poem starts from numbers between 1 to twelve 

#functions
#a  method containting a match statement that starts from 1 to twelve  
# method  for the template put first day for 1 ,Tempate ("on  the (______) of christmas ,my Maggi gave to me : 

#a condition that state if the numbber entered is one then it should print without "and" else it should print with it
def template  (number) :
    match(number) :
        case 1 :  day = "First Day"
                  
        case 2 : day = "Second day"
                 
        case 3 :   day = "Third day "
                
        case 4 :  day="Fourth day"
                    
        case 5 :  day="Fifth day"
                
        case 6 :  day = "Sixth day"
                
        case 7 : day = "Seventh day"
                
        case 8 :  day = "Eighth day"
                
        case 9 : day = "Ninth day"
                 
        case 10 :  day = "Tenth day"
                    
        case 11 : day = "Eleventh day"
                    
        case 12 : day = "Twelfth day"
        
        case _: print("INVALID INPUT ")

    temp= "On  the " + day + " Of Christmas ,My Maggi gave to me : "
    return temp



def verse (number) :
    match(number)  :
        case 1 : return"Fufu with egusi"

        case 2 : return"Two gizdodo"

        case 3 :  return "Three party jollof"

        case 4 : return "Four peppered turkey"

        case 5 :  return "Five meat pies"

        case 6 :  return"Six plates of fried rice"

        case 7 : return"Seven portions of moi moi"

        case 8 :  return "Eight pieces of suya"

        case 9 : return "Nine pieces of akara"

        case 10 : return"Ten puff-puffs"

        case 11 : return "Eleven portions of Ofada rice"

        case 12 : return "Twelve pieces of grilled chicken"
        
        case _ : return "INVALID INPUT "









print("============WELCOME TO MAGGI CHRISTMAS EDITION============")
number=int(input("** ENTER NUMBER TO RUN FOOD VERSE  "))
identify=number
temp=template(number)
print(temp + "\n")

for digit in range (number,0,-1) :

    ver = verse(digit)
    if (identify==1) :
            print(ver) 
    else :
        if(digit==1) :
                ver = "And " + verse(digit) 
        print(ver)
        print(" ")

















