import java.util.Scanner;
public class Prime {  
public static void main(String[]args)  {   
Scanner input = new Scanner (System.in);
System.out.println("***************\nenter : \n  1. Deposit \n 2. Withdrawl \n 3. check balance \n 4. exit\n***************");
int digit = input.nextInt();
final int deposit=1000;
int remain=0;
while (digit!=4) {
switch(digit) {     
case 1 : System.out.println("*******\n Deposit\n*******\n 1. Transfer from bank\n Get acct");
break;
case 2 :  System.out.println("*******\n Withdrawl\n 1. Savings account \n 2. current Accuont \n** ******");
int account= input.nextInt();
switch(account) {   
case 1 : case 2 : 
 System.out.println("Enter Amount to Withdrawl ");
 int amount = input.nextInt();
 if (amount<=deposit){
 remain=deposit - amount;
 System.out.println("Withdrawl of " + amount + "  successfully \n Balance remaining is : " + remain); }
else {System.out.println("Insufficient balance " ); } 
}

break;
case 3 : System.out.println("*******\n Balance \n *******\n 1. Enter 1 to check balance");
int balance=0;
balance=deposit;
System.out.println("Your balance is " + balance );
break;




}
System.out.println("press 4 to exit ");
digit=input.nextInt();
}
}
}

