const prompt = require("prompt-sync")();
let digit =Number(prompt("***************\nenter : \n  1. Deposit \n 2. Withdrawl \n 3. check balance \n 4. exit\n***************"));
const deposit=1000;
let remain=0;
while (digit!=4) {
switch(digit) {     
case 1 : console.log("*******\n Deposit\n*******\n 1. Transfer from bank\n Get acct");
break;
case 2 :  account= Number(prompt("*******\n Withdrawl\n 1. Savings account \n 2. current Accuont \n** ******"));
switch(account) {   
case 1 : case 2 : 
 amount =Number(prompt("Enter Amount to Withdrawl "));
 if (amount<=deposit){
 remain=deposit - amount;
 console.log("Withdrawl of " + amount + "  successfully \n Balance remaining is : " + remain); }
else {console.log("Insufficient balance " ); } 
}

break;
case 3 : let check=Number(prompt("*******\n Balance \n *******\n 1. Enter 1 to check balance"));
let balance=0;
balance=deposit;
console.log("Your balance is " + balance );
break;




}
digit=Number(prompt("press 4 to exit "));
}


