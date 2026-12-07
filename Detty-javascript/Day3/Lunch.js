const  removeDuplicateIn = ( array  ) =>   {   

let length = array.length;
let compare=0;
let digit=1;
let newArray =  [length];
for (let counter = 0 ; counter < length ; counter++) {  
compare=array[counter];
for (let count = 0 ; count < digit ; count ++){  
if (newArray[count] ==compare) {break;}
if (newArray[count] !=compare)  { if (count==digit-1)
{newArray[count] = compare;} }

}
digit++;
}
return newArray;
}



let him = [1,2,3,43,43]
console.log( removeDuplicateIn (him) )








