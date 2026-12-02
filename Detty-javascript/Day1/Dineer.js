
const Dinner=(number) => { 

if (number < 50)  { 
 payment= number*160+5000;
 return payment;}
else if (number >=50 && number<=59 )  { 
    payment= number*200+5000;
 return payment; }
else if (number>=60 && number<= 69 )   { 
  payment= number*250+5000;
 return payment;}
else if (number>=70)  { 
  payment= number*500+5000;
 return payment;}
 else {
 return 0;}
 }  

 
 prompt= require("prompt-sync")() ;
 name= prompt("enter  ") ;
 result= Dinner(name);
 console.log(result);
