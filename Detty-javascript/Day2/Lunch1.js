const prompt = require("prompt-sync")();

 digit =Number(prompt("enter number to check primes  "));

let count=2;
let check=0;


while(count < digit)  {   
if (digit % count !=0) {
 inner=2;
 incheck=0;
while (inner< count) { 
if (count % inner!=0) {  }
else{incheck++;}
inner++;}
if (incheck==0)
{ console.log("prime number between number \n " + count);}



}
else { check++;}




count++;}
if (check==0)
{ console.log("it is a prime");}
else{console.log("it is not a prime");}

