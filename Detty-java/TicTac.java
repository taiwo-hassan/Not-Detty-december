import java.util.Scanner;
public class TicTac {
public static void main (String [] args) {
Scanner tic= new Scanner(System.in);
String [][] array={{"1","2","3"},{"4","5","6"},{"7","8","9"}};
for (int count=0;count < 3 ;count++) {
for(int counter=0;counter < 3 ;counter++){
System.out.print(array[count][counter]);
System.out.print(" | ");
}
System.out.println();
System.out.println();
}

String choice;
int stopper=1;
String charac;
int input=0;
while(stopper <= 9) {
if (stopper % 2!=0) {
System.out.println("Player X, select a position (1-9): ");
 choice=tic.next();
charac="X"; }
else {
System.out.println("Player O, select a position (1-9): ");
 choice=tic.next();
charac="O";}

switch(choice) {
case "1" :case "2" : case"3" : input = 0;
break;
case "4": case "5":case "6": input =1;

break;
case "7": case"8":case "9": input =2;
break;
default : stopper--;
System.out.println("INVALID INPUT\n TRY AGAIN");
}
for ( int count2=input;count2 == input ;count2++) {

for( int counter2=0;counter2 < 3 ;counter2++){
String check=array[input][counter2];

if (check.equals(choice)) {
array[input][counter2]=charac;
}

}
}



for (int count3=0;count3 < 3 ;count3++) {
for(int counter3=0;counter3 < 3 ;counter3++){
System.out.print(array[count3][counter3]);
System.out.print(" | ");
}
System.out.println();
System.out.println();
}

stopper++;
}



}
}
