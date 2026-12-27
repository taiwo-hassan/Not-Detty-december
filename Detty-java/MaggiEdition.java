//collect input from user to know where the poem starts from numbers between 1 to twelve 

//Methods
//a  method containting a switch statement that starts from 1 to twelve  
// method  for the template put first day for 1 ,Tempate ("on  the (______) of christmas ,my Maggi gave to me : 

//a condition that state if the numbber entered is one then it should print without "and" else it should print with it 
import java.util.Scanner;
public class MaggiEdition {
public static void main (String [] args) {
Scanner maggi=new Scanner (System.in);
System.out.println("""
============WELCOME TO MAGGI CHRISTMAS EDITION============

** ENTER NUMBER TO RUN FOOD VERSE
""");
int number=maggi.nextInt();
int identify=number;
String template=MaggiMethod.template(number);
System.out.println(template + "\n");

for (;number >=1;number--) {

String verse = MaggiMethod.verse(number);
if (identify==1) {
System.out.printf(""" 
%s%n
""",verse);}
else {
if(number==1) {  verse = "And " + MaggiMethod.verse(number); }
System.out.printf(""" 
%s%n
""",verse);
}

}






}








}

