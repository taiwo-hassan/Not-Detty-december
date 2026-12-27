//collect input from user to know where the poem starts from numbers between 1 to twelve 

//Methods
//a  method containting a switch statement that starts from 1 to twelve  
// method  for the template put first day for 1 ,Tempate ("on  the (______) of christmas ,my Maggi gave to me : 

//a condition that state if the numbber entered is one then it should print without "and" else it should print with it
let template = (number) => {
let day;
switch(number) {
case 1 :  day = "First Day";
break;
case 2 : day = "Second day";
break;
case 3 :   day = "Third day ";
break;
case 4 :  day="Fourth day";
break;
case 5 :  day="Fifth day";
break;
case 6 :  day = "Sixth day";
break;
case 7 : day = "Seventh day";
break;
case 8 :  day = "Eighth day";
break;
case 9 : day = "Ninth day";
break;
case 10 :  day = "Tenth day";
break;
case 11 : day = "Eleventh day";
break;
case 12 : day = "Twelfth day";
break;
default : console.log("INVALID INPUT ");
}
let temp= "On  the " + day + " Of Christmas ,My Maggi gave to me : ";
return temp;

}






 let verse = (number) => {
switch(number)  {
case 1 : return"Fufu with egusi";


case 2 : return"Two gizdodo";

case 3 :  return "Three party jollof";

case 4 : return "Four peppered turkey";

case 5 :  return "Five meat pies";

case 6 :  return"Six plates of fried rice";

case 7 : return"Seven portions of moi moi";


case 8 :  return "Eight pieces of suya";

case 9 : return "Nine pieces of akara";

case 10 : return"Ten puff-puffs";

case 11 : return "Eleven portions of Ofada rice";

case 12 : return "Twelve pieces of grilled chicken";

default : return "INVALID INPUT ";

}
}

























const prompt = require("prompt-sync")();

console.log("============WELCOME TO MAGGI CHRISTMAS EDITION============");
let number=Number(prompt("** ENTER NUMBER TO RUN FOOD VERSE  "));
let identify=number;
 let temp=template(number);
console.log(temp + "\n");

for (;number >=1;number--) {

let ver = verse(number);
if (identify===1) {
console.log(ver); }
else {
if(number==1) {  ver = "And " + verse(number); }
console.log(ver);
console.log(" ");
}






}









