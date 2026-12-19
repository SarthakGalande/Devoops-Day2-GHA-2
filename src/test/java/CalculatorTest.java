import org.example.Calculate;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTest {

    @Test
    void TestAddition(){
        Calculate calc=new Calculate(2,3);
        assertEquals(5,calc.addition());
    }

    @Test
    void TestSubract(){
        Calculate calc=new Calculate(3,3);
        assertEquals(0,calc.subtract());
    }

    @Test
    void TestMutiply(){
        Calculate calc=new Calculate(3,3);
        assertEquals(9,calc.multiply());
    }

    @Test
    void TestDivide(){
        Calculate cal =new Calculate(3,3);
        assertEquals(0,cal.divide());
    }

    @Test
    void testDivideByZero() {
        Calculate calc = new Calculate(10, 0);
        assertThrows(ArithmeticException.class, calc::divide);
    }

}
