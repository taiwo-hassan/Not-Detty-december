import java.util.Scanner;
import java.util.Arrays;
public class Dinner3 {  
public static void main (String[]args)  { 
Scanner input= new Scanner (System.in);
System.out.println ("how many numbers do you want to enter ");
int length = input.nextInt();
int reverse [] = new int[length];
for (int counter=0 ; counter < length; counter++)  { 
System.out.println ("Enter numbers ");
int number = input.nextInt();
reverse[counter]=number;}
int count=0;
if (length % 2==0){
for (count=0 ; count < length/2; count++)  { 
int last=reverse[length-1-count];
int first=reverse[count];
reverse[count]=last;
reverse[length-1-count]= first;
}
}
else {
for ( count=0 ; count < length/2; count++)  { 
int last=reverse[length-1-count];
int first=reverse[count];
int stationary=length/2+1;
reverse[count]=last;
reverse[length-1-count]= first;
}
}
System.out.println(Arrays.toString (reverse));



} 
}
