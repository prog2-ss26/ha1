package htw.berlin.prog2.ha1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Retro calculator")
class CalculatorTest {
//testet ob eine positive Zahl plu eine andere positive Zahl funktioniert
    @Test
    @DisplayName("should display result after adding two positive multi-digit numbers")
    void testPositiveAddition() {
        Calculator calc = new Calculator();

        calc.pressDigitKey(2);
        calc.pressDigitKey(0);
        calc.pressBinaryOperationKey("+");
        calc.pressDigitKey(2);
        calc.pressDigitKey(0);
        calc.pressEqualsKey();

        String expected = "40";
        String actual = calc.readScreen();

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("should display result after getting the square root of two")
    void testSquareRoot() {  // testet die wurzel von 2 ob das geht
        Calculator calc = new Calculator();

        calc.pressDigitKey(2);
        calc.pressUnaryOperationKey("√");

        String expected = "1.41421356";
        String actual = calc.readScreen();

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("should display error when dividing by zero")
    void testDivisionByZero() {  //testet ob wenn durch 0 geteilt wird auch error angezeigt wird
        Calculator calc = new Calculator();

        calc.pressDigitKey(7);
        calc.pressBinaryOperationKey("/");
        calc.pressDigitKey(0);
        calc.pressEqualsKey();

        String expected = "Error";
        String actual = calc.readScreen();

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("should display error when drawing the square root of a negative number")
    void testSquareRootOfNegative() { // wenn eine negative Zahl eingegeben wird auch error
        Calculator calc = new Calculator();

        calc.pressDigitKey(7);
        calc.pressNegativeKey();
        calc.pressUnaryOperationKey("√");

        String expected = "Error";
        String actual = calc.readScreen();

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("should not allow multiple decimal dots")
    void testMultipleDecimalDots() { //testet das nur ein punkt angezeigt wird
        Calculator calc = new Calculator();

        calc.pressDigitKey(1);
        calc.pressDotKey();
        calc.pressDigitKey(7);
        calc.pressDotKey();
        calc.pressDigitKey(8);

        String expected = "1.78";
        String actual = calc.readScreen();

        assertEquals(expected, actual);
    }


    //TODO hier weitere Tests erstellen


    @Test
    @DisplayName("should test if two numbers multiplied work")
    void testMultiplyPositiveNumber() {
        Calculator calc = new Calculator();

        calc.pressDigitKey(4);
        calc.pressBinaryOperationKey("x");
        calc.pressDigitKey(4);
        calc.pressEqualsKey();

        String expected = "16";
        String actual = calc.readScreen();

        assertEquals(expected, actual);
    }
    //zwei mal gleich drücken rechnet weiter

    @Test
    @DisplayName("should not allow double equal button ad continue")
       void testDoubleEqualCalculation() {
            Calculator calc = new Calculator();
            calc.pressDigitKey(1);
            calc.pressDigitKey(4);
            calc.pressBinaryOperationKey("+");
            calc.pressDigitKey(2);
            calc.pressEqualsKey();
            calc.pressEqualsKey();

            String expected = "16";
            String actual = calc.readScreen();

            assertEquals(expected, actual);
        }
@Test
    @DisplayName("should do nothing when equal is pressed without an operation ")
    void testEqualOperation(){
        Calculator calc = new Calculator();

        calc.pressDigitKey(1);
        calc.pressDigitKey(4);
        calc.pressEqualsKey();

        String expected = "14";
        String actual = calc.readScreen();

        assertEquals(expected, actual);
}
@Test
    @DisplayName("Press clear one time should remove one digit")
    void testpressClearOneTimes(){
        Calculator calc = new Calculator();
        calc.pressDigitKey(1);
        calc.pressDigitKey(9);
        calc.pressDigitKey(4);
        calc.pressClearKey();

        String expected = "19";
        String actual = calc.readScreen();
        assertEquals(expected, actual);
    }



}

