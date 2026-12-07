const prompt = require("prompt-sync")();
length =Number(prompt("how many numbers do you want to enter "));
reverse=[length];
for (let counter=0 ; counter <length; counter++)  { 
number = Number(prompt ("Enter numbers "));
reverse[counter]=number;}
for (let count=0 ; count < Math.floor(length/2); count++)  { 
 let last=reverse[length-1-count];
let first=reverse[count];
reverse[count]=last;
reverse[length-1-count]= first;
}


console.log( (reverse));



