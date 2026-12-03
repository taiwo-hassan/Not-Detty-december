import java.util.Scanner;
public class Prime {  
public static void main(String[]args)  {   
Scanner input = new Scanner (System.in);
System.out.println("enter number to guess");
int digit = input.nextInt();
final int secretNumber=7;
while(digit!=7) { 
 if(digit > secretNumber) {   
System.out.println("You are almost there\n the number you entered is greater ");
digit = input.nextInt();
}
else if(digit < secretNumber) {   
System.out.println("You are almost there\n the number you entered is lower ");
digit = input.nextInt();
}

}
if (digit==secretNumber)  { 
System.out.println("Congratulations \n you guessed right.");




}





}
}
