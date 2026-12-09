public class CreditCard {    
public static int  check (long number) {
int count = 1;
int counter=0;
while ( number/10>0) {
long digit=number % 10 ;
number/=10;
count++;
}
return count;
}





public static int []  filling ( long number) {
int length= check(number);
int [] contain = new int [length];
int counter=0;
while ( counter < length ) {
long digit=number % 10 ;
contain[counter] = (int)digit;
number/=10;
counter++;
}
return contain;


}
public static String identity (long number) {  
int array [] = filling(number);
int length=array.length;
if (array[length-1]==4){
return "Visa Card";}
else if ( array[length-1]==5)  {  
return "Master Card";}
else if(array[length-1]==6)  {
return "Discover Card" ;}
else if (array[length-1]==3 && array[length-2]==7){ 
return "American Express Cards";}
else {
return "not identifiable";}
}
public static int rightSum (int [] number) { 
int length=number.length;
int sum=0;
for (int count=1;count < length ; count+=2){
int multiply=number[count] * 2;
int [] split= filling(multiply);
int len=split.length;
if (len==2){ 

sum+=split[0] + split[1];
}
else {
sum += multiply;}
}
return sum;
}
public static String oddSum (int [] number) { 
int sum=0;
int length= number.length;
for (int count =0 ; count < length ; count+=2){
sum+=number[count];
}
int even= rightSum(number);
sum+=even;
if (sum % 10 ==0) {
return "VALID";}
else {
return "INVALID";}
}
}








