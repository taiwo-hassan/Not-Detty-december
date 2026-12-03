const petal = ( digit, number) =>  {   
 even=0;
 even2=0;
 odd1=0;
 odd2=0;
if (digit % 2 == 0 ) {
 even=digit;}
else{ odd1=digit;}

if (number% 2 == 0 ) {
 even2=number;}
else{ odd2=number;}

if(digit===even &&   number=== odd2)  {
return true;}
else if (digit===odd1 &&   number=== even2)
{return true;}
else {return false;}
}


prompt= require("prompt-sync")();
let numbe= Number(prompt("enter number"));
let digi= Number(prompt("enter digit"));
console.log(petal( digi, numbe));
