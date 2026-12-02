public class Break1 {
public static String capital (String word) { 
 
 int length = word.length();
 int count = 0; 
 String sentence =" ";
 while ( count < length ) {
 char letter = word.charAt(count);
 int digit = (int)letter - 32 ;
 sentence += (char)digit + " "; 
 count++;  }
return sentence;



}




}
