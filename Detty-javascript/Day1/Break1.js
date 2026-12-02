const Capital = (word) => {
 length = word.length;
count = 0; 
sentence =" ";
 while ( count < length ) {
 letter = word.charAt(count);
  digit =Number(letter )- 32 ;
 sentence += digit; 
 count++;  }
return sentence;



}




prompt= require("prompt-sync")()
let name= prompt("enrerr   ");
console.log(Capital(name));







