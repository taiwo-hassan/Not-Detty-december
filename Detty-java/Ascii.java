import java.util.Scanner;
public class Ascii {
public static void main (String [] args) {
char [] [] shape = {{' ',' ',' ',' ',' ',' ',' ',' ',' '},{' ',' ',' ',' ',' ',' ',' ',' ',' '},{' ',' ',' ',' ',' ',' ',' ',' ',' '},{' ',' ',' ',' ',' ',' ',' ',' ',' '},{' ',' ',' ',' ',' ',' ',' ',' ',' '},{' ',' ',' ',' ',' ',' ',' ',' ',' '},{' ',' ',' ',' ',' ',' ',' ',' ',' '},{' ',' ',' ',' ',' ',' ',' ',' ',' '},{' ',' ',' ',' ',' ',' ',' ',' ',' '} };
Scanner input=new Scanner (System.in);
System.out.print("""
ROW=============COLUMN======================
0    1   2    3   4    5   6    7       8  

""");
 System.out.println("==========There are 8 rows and 9 columns  to draw===========");

for(int number=0;number < 8;number++) {
 System.out.println(" ===========Now for row"+ number + " ==========\n===========Enter number of character in the row=========== ");
 int numOfCharac=input.nextInt();
 
  System.out.println("===========Enter symbol to represent character=========== ");
 char symbol=input.next().charAt(0);
 for(int column=0;column < numOfCharac;column++) {
System.out.println("===========enter column number to place  character  (0-8)===========");
int position=input.nextInt();
shape[number][position]=symbol;
 
 }

 }
 
 for(int row=0;row < 8 ;row++) {
for(int column=0;column < 9 ;column++){
System.out.print(shape[row][column]);
}
System.out.println();
}
 
 

}


}
