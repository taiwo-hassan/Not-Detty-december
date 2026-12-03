import java.util.Scanner;
public class Prime {  
public static void main(String[]args)  {   
Scanner input = new Scanner (System.in);
System.out.println("enter number to check primes");
int digit = input.nextInt();
int count=2;
int check=0;


while(count < digit)  {   
if (digit % count !=0) {
int inner=2;
int incheck=0;
while (inner< count) { 
if (count % inner!=0) {  }
else{incheck++;}
inner++;}
if (incheck==0)
{ System.out.println("prime number between number \n " + count);}



}
else { check++;}




count++;}
if (check==0)
{ System.out.println("it is a prime");}
else{System.out.println("it is not a prime");}
}
}
