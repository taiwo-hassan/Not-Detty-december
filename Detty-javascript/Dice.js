const NumberOfTimes=10;
let check = [2,3,4,5,6,7,8,9,10,11,12];
let number2=0;
let number3=0;
let number4=0;
let number5=0;
let number6=0;
let number7=0;
let number8=0;
let number9=0;
let number10=0;
let number11=0;
let number12=0;
let secondRoll=0;
let firstRoll=0;
let sum=0;
for(let count=1;count<=NumberOfTimes;count++) {

for(let twoDice=1;twoDice<=2;twoDice++) {
let roll = Math.random(1,7);

if (twoDice==1) {
firstRoll=roll;
}
else if (twoDice==2) {
secondRoll=roll;
}

sum=firstRoll + secondRoll;

}


for(let indexCompare=0;indexCompare < 11 ; indexCompare++) {
switch(indexCompare) {
case 0 : if(check[indexCompare]==sum) { number2++;}
break;

case 1 : if(check[indexCompare]==sum) { number3++;}
break;

case 2 : if(check[indexCompare]==sum) { number4++;}
break;

case 3 : if(check[indexCompare]==sum) { number5++;}
break;

case 4 : if(check[indexCompare]==sum) { number6++;}
break;

case 5 : if(check[indexCompare]==sum) { number7++;}
break;

case 6 : if(check[indexCompare]==sum) { number8++;}
break;

case 7 : if(check[indexCompare]==sum) { number9++;}
break;

case 8 : if(check[indexCompare]==sum) { number10++;}
break;

case 9 : if(check[indexCompare]==sum) { number11++;}
break;

case 10 : if(check[indexCompare]==sum) { number12++;}
break;


default : {console.log("Invalid"); }

}
}
}

console.log("============================================\n Possible number of dice sum \t  Times encountered ");
console.log(" 2                              \t " + number2 + "\n 3                              \t " + number3+ "\n 4                              \t " + number4 + " \n 5                               \t " + number5 + "\n 6                              \t " + number6+ "\n 7                              \t " + number7 + "\n 8                              \t " + number8+ "\n 9                              \t " + number9 + "\n 10                              \t " + number10  + "\n 11                              \t " + number11 + "\n 12                              \t " + number12 );

console.log("============================================");







