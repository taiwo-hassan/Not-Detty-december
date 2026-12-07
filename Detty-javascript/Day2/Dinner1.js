
let Max =( digit) => {
let large=0;
 let large2=0;
 length= digit.length;
for( counte=0;counte< length;counte++) {
if (counte==0)  { 
 large = digit[counte];}
if (large <digit[counte]) {
large = digit[counte];}
}
for( count=0; count< length ; count++) {
if (count==0) {
large2=digit[count];
}

if (large2 <digit[count] && digit[count]!=large) {
large2 = digit[count];
}

}
return  large2;

}
const prompt= require("prompt-sync")();
let result=[];
for (let count=0; count<5;count++)  { 
 let enter =  Number(prompt("enter number : " ) );
result[count]=enter;}
let me = Max(result) ;
console.log("Second largest is " + me);









