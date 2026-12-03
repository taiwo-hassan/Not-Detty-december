const prompt=require("prompt-sync")();
digit =Number(prompt("enter number to guess"));
const secretNumber=7;
while(digit!=7) { 
    
    if(digit > secretNumber) {   
        digit = Number(prompt("You are almost there\n the number you entered is greater ") );
        
}
    else if(digit < secretNumber) {   
                digit = Number(prompt("You are almost there\n the number you entered is lower "));
       
}

if (digit==secretNumber)  { 
        console.log("Congratulations \n you guessed right.");
}







}
