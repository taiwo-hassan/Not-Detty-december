public class Breafast2 {  
public static boolean petal(int digit,int number)  {   
int even=0;
int even2=0;
int odd1=0;
int odd2=0;
if (digit % 2 == 0 ) {
 even=digit;}
else{ odd1=digit;}

if (number% 2 == 0 ) {
 even2=number;}
else{ odd2=number;}

if(digit==even &&   number== odd2)  {
return true;}
else if (digit==odd1 &&   number== even2)
{return true;}
else {return false;}

}



}
