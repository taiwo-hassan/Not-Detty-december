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
int winX=0;
int winO=0;
while(stopper <= 9) {
if (stopper % 2!=0) {
System.out.println("Player X, select a position (1-9): ");
 choice=tic.next();
charac="X";
winX++;}
else {
System.out.println("Player O, select a position (1-9): ");
 choice=tic.next();
charac="O";
winO++;}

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

//horizontal win
if(winX>=3) {
int win=0;
for (int horizontal=0;horizontal< 3;horizontal++) {
win=0;
for(int counter3=0;counter3 < 3 ;counter3++){
if(array[horizontal][counter3]=="X") {
win++;}
}
if(win==3) {System.out.println("YOU WIN");  break;}
}
if(win==3) {  break;}


}

if(winO>=3) {
int wino=0;
for (int horizonta=0;horizonta < 3;horizonta++) {
wino=0;
for(int counter4=0;counter4 < 3 ;counter4++){
if(array[horizonta][counter4]=="O") {
wino++;}
}
if(wino==3) {System.out.println("YOU WIN");  break;}
}
if(wino==3) {  break;}
}
//diagonal win
if(array[0][0]=="X" && array[1][1]=="X" && array[2][2]=="X"){
System.out.println("YOU WIN");  break;}

if(array[0][0]=="O" && array[1][1]=="O" && array[2][2]=="O"){
System.out.println("YOU WIN");  break;}

if(array[0][2]=="X" && array[1][1]=="X" && array[2][0]=="X"){
System.out.println("YOU WIN");  break;}

if(array[0][2]=="O" && array[1][1]=="O" && array[2][0]=="O"){
System.out.println("YOU WIN");  break;}
stopper++;
}



}
}
