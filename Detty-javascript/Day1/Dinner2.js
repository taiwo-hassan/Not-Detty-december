const prompt= require ("prompt-sync")();

let guest=prompt("enter Number of Guest");
let remain=guest;
let pizza =Number(prompt("**************\nenter pizza type\n 1.Sapa type \n 2.Small Money \n3. Big boys \n 4.Odogwu\n**************   : "));
let buy=0;
let price=0;
let slice=0;

switch (pizza) {
case 1 : 
if (guest%4===0) { 
 buy= guest/4;
 price= buy * 2500;
console.log("**************\nNumbers of boxes to buy = " + buy + "\n Number left over slices after serving =  0 \n Price = " + price + "\n **************");
}
else { while(guest%4!=0) { 
guest++;
 buy= guest/4;
price= buy * 2500;
 slice= guest - remain;
}
console.log("**************\nNumbers of boxes to buy = " + buy + "\n Number left over slices after serving =  0 \n Price = " + price + "\n **************");
}
                      break;

case 2 : 
if (guest%6==0) { 
 buy= guest/6;
price= buy * 2900;
console.log("**************\nNumbers of boxes to buy = " + buy + "\n Number left over slices after serving =  0 \n Price = " + price + "\n **************");
}
else { while(guest%6!=0) { 
guest++;
buy= guest/6;
 price= buy * 2900;
 slice= guest - remain;
}
console.log("**************\nNumbers of boxes to buy = " + buy + "\n Number left over slices after serving =  0 \n Price = " + price + "\n **************");
}
break;

case 3 : 
if (guest%8==0) { 
 buy= guest/8;
 price= buy * 4000;
console.log("**************\nNumbers of boxes to buy = " + buy + "\n Number left over slices after serving =  0 \n Price = " + price + "\n **************");
}
else { while(guest%8!=0) { 
guest++;
 buy= guest/8;
 price= buy * 4000;
 slice= guest - remain;
}
console.log("**************\nNumbers of boxes to buy = " + buy + "\n Number left over slices after serving =  0 \n Price = " + price + "\n **************");
}
break;

case 4 : 
if (guest%12==0) { 
 buy= guest/12;
price= buy * 5200;
console.log("**************\nNumbers of boxes to buy = " + buy + "\n Number left over slices after serving =  0 \n Price = " + price + "\n **************");
}
else { while(guest%12!=0) { 
guest++;
 buy= guest/12;
price= buy * 5200;
 slice= guest - remain;
}
console.log("**************\nNumbers of boxes to buy = " + buy + "\n Number left over slices after serving =  0 \n Price = " + price + "\n **************");
}
break;

}

