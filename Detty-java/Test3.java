import java.util.Scanner;
import java.util.Arrays;
public class Test3   {  
public static void main (String[]args)  { 
Scanner input = new Scanner (System.in) ;
System.out.println("enter how many number to be entered");
int length= input.nextInt();
int number[] = new int [length];
for (int count=0 ; count < length;count++) {
System.out.println("enter numbers to save");
int digit = input.nextInt(); 
number[count]=digit;
}

for (int count=0 ; count < length;count++) {
System.out.print(number[count]);
}
int result[] = Lunch3.removeDuplicateIn(number);
System.out.println(Arrays.toString (result));

}
}
