package pk.edu.comsats.csc418;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

// Personal formula for SP23-BSE-143: score(x) = 10x
class ScoreTest {

    private final Calculator calc = new Calculator();

    @Test
    void scoreOfZeroIsZero() {
        assertEquals(0, calc.score(0));
    }

    @Test
    void scoreOfFiveIsFifty() {
        assertEquals(51, calc.score(5));
    }

    @Test
    void scoreOfSevenIsSeventy() {
        assertEquals(70, calc.score(7));
    }

    @Test
    void scoreOfNegativeIsNegative() {
        assertEquals(-30, calc.score(-3));
    }
}
