import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions; 
public class TestDuplicate{



    

      @Test
    public static void testThatDuplicate_OfNumbersAreRemoved(){

      int[] actual = {1,2,2,3,3,4,5,1};
      int[] expected = {1, 2, 3, 4, 5};    

      assertEquals(actual, expected);


    }
}
