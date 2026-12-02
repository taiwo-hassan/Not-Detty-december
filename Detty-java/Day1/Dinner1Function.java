
public class Dinner1Function{ 
public static int  delivery (int number)  { 

if (number < 50)  { 
 int payment= number*160+5000;
 return payment;}
else if (number >=50 && number<=59 )  { 
    int payment= number*200+5000;
 return payment; }
else if (number>=60 && number<= 69 )   { 
  int payment= number*250+5000;
 return payment;}
else if (number>=70)  { 
  int payment= number*500+5000;
 return payment;}
 else {
 return 0;}
 }  

 }
