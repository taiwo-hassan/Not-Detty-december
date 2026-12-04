
import java.util.Scanner;
public class Snack1 {
public static int Max ( int[] digit) {


int large=0;
int large2=0;
int length= digit.length;
for(int counte=0;counte< length;counte++) {
if (counte==0)  { 
 large = digit[counte];}
if (large <digit[counte]) {
large = digit[counte];}
}
for(int count=0; count< length ; count++) {
if (count==0) {
large2=digit[count];
}

if (large2 <digit[count] && digit[count]!=large) {
large2 = digit[count];
}

}
return  large2;

}
public static void   main(String[]args) {
Scanner input=new Scanner (System.in);
int number[]= new int [5];
for(int me=0;me< 5 ; me++) {
System.out.println("enter numbers : ");
int how = input.nextInt();

number[me]=how; 
}
int result = Snack1.Max(number);
System.out.println("Second largest is " + result);

}



}






