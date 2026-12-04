public class Lunch3 {  
public static int [] removeDuplicateIn (int [] array )  {     
int length = array.length;
int integer=0;
int compare;
int newArray [] = new int [length];
for (int counter = 0 ; counter < length ; counter++) {  

for (int count = 0 ; count < length ; count++)  { 
if (integer<=length-1) { 
compare=array[integer];}
if (compare==array[count])  {  
System.out.println("index " + count + "contains same " );
}
}
if (compare != array[count]){
newArray[integer]=  compare }

integer++;
}
return newArray;
}



}
