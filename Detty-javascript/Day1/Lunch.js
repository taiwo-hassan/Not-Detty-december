const prompt= require("prompt-sync")() ; 
 count=1;
let store = [];
 index= 0;
 digit=0;
while ( digit!=22)  {  
let  number = Number(prompt("enter any number ")) ;


if ( number>=1 && number <=15)  { 
store[index]=number;

index++;}
else {console.log("invalid");}

digit=Number(prompt("enter 22 to quit or any number to continue")) ;

}
for ( integer=0; integer < index; integer++) {

 star= store [integer];

for( shape=1;shape<=star;shape++){
process.stdout.write("*"); } 
}













