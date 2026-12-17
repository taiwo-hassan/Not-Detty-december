let number;
let Day =(number) => {
switch (number)  {
case 1 :  console.log( "*******First Day*******" );
break;
case 2  :  console.log( "*******Second Day*******") ;
break;
case 3  :  console.log( "*******Third Day*******" );
break;
case 4  :  console.log( "*******Fourth Day*******" );
break;
case 5  :  console.log( "*******Fifth Day*******" );
break;
case 6 :  console.log( "*******Sixth Day*******" );
break;
case 7  :  console.log( "*******Seventh Day*******" );
break;
case 8  :  console.log( "*******Eighth Day") ;
break;
case 9 :  console.log( "*******Ninth Day*******" );
break;
case 10 :  console.log( "*******Tenth Day") ;
break;
case 11 :  console.log( "*******Eleventh Day*******" );
break;
case 12  :  console.log( "*******Twelfth Day******") ;
break;
}
}





let Verse=( number) => {
switch(number) {   
case 1 : console.log(" On the first day of Christmas my true love sent to me\n A partridge in a pear tree  ");
break;
case 2 :console.log("On the second day of Christmas\nMy true love gave to me\nTwo turtle doves\nAnd a partridge in a pear tree");
    break;
case 3:console.log("On the third day of Christmas\nMy true love gave to me\nThree French hens\nTwo turtle doves\nAnd a partridge in a pear tree ");
break;

case 4:console.log("On the fourth day of Christmas\nMy true love gave to me\nFour calling birds\nThree French hensTwo turtle doves\nAnd a partridge in a pear tree");
break;
case 5:console.log("On the fifth day of Christmas\nMy true love gave to me\nFive golden rings\nFour calling birds\nThree French hens\nTwo turtle doves\nAnd a partridge in a pear tree ");
break;
case 6:console.log("On the sixth day of Christmas\nMy true love gave to me\nSix geese a-laying\nFive golden rings\nFour calling birds\nThree French hens\nTwo turtle doves\nAnd a partridge in a pear tree");
break;

case 7:console.log("On the seventh day of Christmas\nMy true love gave to me\nSeven swans a-swimming\nSix geese a-laying\nFive golden rings\nFour calling birds\nThree French hens\nTwo turtle doves\nAnd a partridge in a pear tree");
break;
case 8:console.log("On the eighth day of Christmas\nMy true love gave to me\nEight maids a-milking\nSeven swans a-swimming\nSix geese a-laying\nFive golden rings\nFour calling birds\nThree French hens\nTwo turtle doves\nAnd a partridge in a pear tree");
break;
case 9:console.log("On the ninth day of Christmas\nMy true love gave to me\nNine ladies dancing\nEight maids a-milking\nSeven swans a-swimming\nSix geese a-laying\nFive golden rings\nFour calling birds\nThree French hens\nTwo turtle doves\nAnd a partridge in a pear tree");
break;
case 10:console.log("On the tenth day of Christmas\nMy true love gave to me\nTen lords a-leaping\nNine ladies dancing\nEight maids a-milking\nSeven swans a-swimming\nSix geese a-laying\nFive golden rings\nFour calling birds\nThree French hens\nTwo turtle doves\nAnd a partridge in a pear tree");
break;

case 11:console.log("On the eleventh day of Christmas\nMy true love gave to me\nEleven pipers piping\nTen lords a-leaping\nNine ladies dancing\nEight maids a-milking\nSeven swans a-swimming\nSix geese a-laying\nFive golden rings\nFour calling birds\nThree French hens\nTwo turtle doves\nAnd a partridge in a pear tree");
break;

case 12:console.log("On the twelfth day of Christmas\nMy true love gave to me\nTwelve drummers drumming\nEleven pipers piping\nTen lords a-leaping\nNine ladies dancing\nEight maids a-milking\nSeven swans a-swimming\nSix geese a-laying\nFive golden rings\nFour calling birds\nThree French hens\nTwo turtle doves\nAnd a partridge in a pear tree");
break;

}


}






for(let count=1;count<=12;count++){


let result=Day(count);
let result1=Verse(count);
console.log(" ");
}






