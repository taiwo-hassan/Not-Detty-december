digit =int(input("***************\nenter : \n  1. Deposit \n 2. Withdrawl \n 3. check balance \n 4. exit\n***************"))
deposit=1000
remain=0
while (digit!=4) :
    match(digit)  :    
        case 1 :
            print("*******\n Deposit\n*******\n 1. Transfer from bank\n Get acct")
            break
        case 2 : 
                account= int(input("*******\n Withdrawl\n 1. Savings account \n 2. current Accuont \n** ******"))
                match(account)  :  
                            case 1 | 2 : 
                                amount =int(input("Enter Amount to Withdrawl "))
                                if (amount<=deposit) :
                                        remain=deposit - amount
                                        print("Withdrawl of " ,amount ,"  successfully \n Balance remaining is : " , remain) 
                                else :
                                        print("Insufficient balance " )  
                break
        case 3 :
                 check=int(input("*******\n Balance \n *******\n 1. Enter 1 to check balance"))
                 balance=0
                 balance=deposit
                 print("Your balance is " ,balance )
                 break

digit=int(input("press 4 to exit "))



