//import random number 
//use a loop tto make it run only 36 million  times
//for the first time it will do for the first die and second die 
//to do these we can creaate two Random object types  
//or make the same random run two times using an inner loop
// use a if condition to shw a text for the first die and second die 
//the range for random is from 1 to 7 so it will stop at 6
//add them to gether
// then check if the sum is equal to a element in an array2 to 12
//then use a switch to add one for each element found then print how many times the number is gotten
//then show  in a tabular manner what first die rolled and what second die rolled their sum and how many times it came up




import java.util.Random;
public class Dice {
public static void main(String[]args)  {
int NumberOfTimes=36_000_000;
int [] check = {2,3,4,5,6,7,8,9,10,11,12};
Random die = new Random();
int number2=0;
int number3=0;
int number4=0;
int number5=0;
int number6=0;
int number7=0;
int number8=0;
int number9=0;
int number10=0;
int number11=0;
int number12=0;
int secondRoll=0;
int firstRoll=0;
int sum=0;
for(int count=1;count<=NumberOfTimes;count++) {

for(int twoDice=1;twoDice<=2;twoDice++) {
int roll = die.nextInt(1,7);
if (twoDice==1) {
firstRoll=roll;
}
else if (twoDice==2) {
secondRoll=roll;
}

sum=firstRoll + secondRoll;

}


for(int indexCompare=0;indexCompare < 11 ; indexCompare++) {
switch(indexCompare) {
case 0 : if(check[indexCompare]==sum) { number2++;}
break;

case 1 : if(check[indexCompare]==sum) { number3++;}
break;

case 2 : if(check[indexCompare]==sum) { number4++;}
break;

case 3 : if(check[indexCompare]==sum) { number5++;}
break;

case 4 : if(check[indexCompare]==sum) { number6++;}
break;

case 5 : if(check[indexCompare]==sum) { number7++;}
break;

case 6 : if(check[indexCompare]==sum) { number8++;}
break;

case 7 : if(check[indexCompare]==sum) { number9++;}
break;

case 8 : if(check[indexCompare]==sum) { number10++;}
break;

case 9 : if(check[indexCompare]==sum) { number11++;}
break;

case 10 : if(check[indexCompare]==sum) { number12++;}
break;


default : {System.out.println("Invalid"); }

}
}
}

System.out.println("============================================\n Possible number of dice sum \t  Times encountered ");
System.out.println(" 2                              \t " + number2 + "\n 3                              \t " + number3+ "\n 4                              \t " + number4 + " \n 5                               \t " + number5 + "\n 6                              \t " + number6+ "\n 7                              \t " + number7 + "\n 8                              \t " + number8+ "\n 9                              \t " + number9 + "\n 10                              \t " + number10  + "\n 11                              \t " + number11 + "\n 12                              \t " + number12 );

System.out.println("============================================");


}
}




