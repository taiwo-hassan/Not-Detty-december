 let count=1;
 let save=0;
 let number=1;
 let newNumber=0;
 while (count <=10) { 
newNumber=save+number;
save=number;
number=newNumber;
count++;
 console.log("Fibonacci numbers \n"  +  newNumber);

 }

