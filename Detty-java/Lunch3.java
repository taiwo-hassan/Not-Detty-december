public class Lunch3 {  
public static int [] removeDuplicateIn (int [] array )  {     
int length = array.length;

int compare=0;
int digit=0;
int newArray [] = new int [length];
for (int counter = 0 ; counter < length ; counter++) {  
compare=array[counter];
int integer=0;
for (int count = 0 ; count < length ; count ++){   
if (compare==array[digit])  { newArray[digit] = compare; }

else{newArray[digit] = compare; }
}
digit++;
}
return newArray;
}
}
