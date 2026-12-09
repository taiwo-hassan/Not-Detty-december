import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public  class CreditTest { 
@Test
public void valid() { 
//Given
long number=1234567891011121L;
//when
long [] expectedResult= {1,2,3,4,5,6,7,8,9,1,0,1,1,1,2,1};
int length=expectedResult.length;
int actual = CreditCard.check(number);
//check
assertEquals(length,actual);


}

@Test
public void fill () { 
long number=1234567891011121L;
//when
int [] expectedResult= {1,2,1,1,1,0,1,9,8,7,6,5,4,3,2,1};
int [] actual= CreditCard.filling(number);
assertArrayEquals(expectedResult,actual);
}
@Test
public void look () { 
//given
long array=5134567891011121L;
String expectedResult="Master Card";
String actual=CreditCard.identity(array);
assertEquals(expectedResult,actual);
}
@Test
public void add () { 
//given
int [] number= {1,2,1,1,1,0,1,9,8,7,6,5,4,3,2,1};
//when
int expected=29;
int actual=CreditCard.rightSum(number);
assertEquals(expected,actual);
}
@Test
public void odd () {
//given
int [] number= {1,2,1,1,1,0,1,9,8,7,6,5,4,3,2,1};
//when
String expected="INVALID";
String actual=CreditCard.oddSum(number);
assertEquals(expected,actual);
}
}




