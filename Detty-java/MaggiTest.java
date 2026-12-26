import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
public class MaggiTest {
@Test 
public void template () {

//Given
int number=2;

//when
String expectedResult="On Second day Of Christmas ,My Maggi gave to me : ";


String actualResult=MaggiMethod.template(number);

//then
assertEquals(expectedResult,actualResult);

}
@Test
public void verse () {
//given
int number=12;
//when
String expectedResult ="Twelve pieces of grilled chicken";

String actualResult = MaggiMethod.verse(number);
//then
assertEquals(expectedResult,actualResult);

}



}
