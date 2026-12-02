import java.util.Scanner;
public class Lunch { 
public static void main (String[]args) {   
Scanner input = new Scanner (System.in) ;

int count=1;
int store[] = new int[1];
int index= count-1;
int digit=0;
while ( digit!=22)  {  
System.out.println ("enter any number ") ;
int number = input.nextInt();

if ( number>=1 && number <=15)  { 
store=new int[count];
store[index]=number;
count++;
index++;}
else {System.out.println ("invalid");}

System.out.println ("enter 22 to quit or any number to continue") ;
digit= input.nextInt();

}
for (int integer=0; integer < count-1; integer++) {

int star= store [integer];

for(int shape=1;shape<=star;shape++){
System.out.print("*"); } 
}






}





}
