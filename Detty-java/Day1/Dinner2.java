import java.util.Scanner;
public class Dinner2 { 
public static void main (String[]args) {   
Scanner input = new Scanner (System.in) ;
System.out.println("enter Number of Guest");
int guest= input.nextInt();
int remain=guest;
System.out.println("**************\nenter pizza type\n 1.Sapa type \n 2.Small Money \n3. Big boys \n 4.Odogwu\n**************");
int pizza = input.nextInt();
int buy=0;
int price=0;
int slice=0;

switch (pizza) {
case 1 : 
if (guest%4==0) { 
 buy= guest/4;
 price= buy * 2500;
System.out.println("**************\nNumbers of boxes to buy = " + buy + "\n Number left over slices after serving =  0 \n Price = " + price + "\n **************");
}
else { while(guest%4!=0) { 
guest++;
 buy= guest/4;
price= buy * 2500;
 slice= guest - remain;
}
System.out.println("**************\nNumbers of boxes to buy = " + buy + "\n Number left over slices after serving =  0 \n Price = " + price + "\n **************");
}
                      break;

case 2 : 
if (guest%6==0) { 
 buy= guest/6;
price= buy * 2900;
System.out.println("**************\nNumbers of boxes to buy = " + buy + "\n Number left over slices after serving =  0 \n Price = " + price + "\n **************");
}
else { while(guest%6!=0) { 
guest++;
buy= guest/6;
 price= buy * 2900;
 slice= guest - remain;
}
System.out.println("**************\nNumbers of boxes to buy = " + buy + "\n Number left over slices after serving =  0 \n Price = " + price + "\n **************");
}
break;

case 3 : 
if (guest%8==0) { 
 buy= guest/8;
 price= buy * 4000;
System.out.println("**************\nNumbers of boxes to buy = " + buy + "\n Number left over slices after serving =  0 \n Price = " + price + "\n **************");
}
else { while(guest%8!=0) { 
guest++;
 buy= guest/8;
 price= buy * 4000;
 slice= guest - remain;
}
System.out.println("**************\nNumbers of boxes to buy = " + buy + "\n Number left over slices after serving =  0 \n Price = " + price + "\n **************");
}
break;

case 4 : 
if (guest%12==0) { 
 buy= guest/12;
price= buy * 5200;
System.out.println("**************\nNumbers of boxes to buy = " + buy + "\n Number left over slices after serving =  0 \n Price = " + price + "\n **************");
}
else { while(guest%12!=0) { 
guest++;
 buy= guest/12;
price= buy * 5200;
 slice= guest - remain;
}
System.out.println("**************\nNumbers of boxes to buy = " + buy + "\n Number left over slices after serving =  0 \n Price = " + price + "\n **************");
}
break;

}
}
}
