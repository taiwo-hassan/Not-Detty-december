import java.util.Scanner;
public  class DisplayCreditCard { 
public static void main (String [] args)  {    
Scanner creditCollector = new Scanner (System.in);
System.out.println("Hello,Kindly Enter Card details to Verify");
long cardNumber= creditCollector.nextLong();
System.out.println("***************\nCredit Card Type: "  + CreditCard.identity(cardNumber)+"\nCredit Card Number: "  + cardNumber+"\nCredit Card Digit: "  + CreditCard.check(cardNumber) );

int [] result = CreditCard.filling(cardNumber);
System.out.println("Credit Card validity Status : " + CreditCard.oddSum(result) + "\n***************");





}
}
