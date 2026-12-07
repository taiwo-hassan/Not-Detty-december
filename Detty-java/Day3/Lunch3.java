public class Lunch3 {  
public static int [] removeDuplicateIn (int [] array )  {     
int length = array.length;
int hap = 0;
int compare=0;
int digit=1;
int newArray [] = new int [length];
for (int counter = 0 ; counter < length ; counter++) {  
compare=array[counter];
for (int count = 0 ; count < digit ; count ++){  
if (newArray[count] ==compare) {break;}
if (newArray[count] !=compare)  { if (count==digit-1)
{newArray[count] = compare;} }

}
digit++;
}
return newArray;
}
}







