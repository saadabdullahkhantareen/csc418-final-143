package pk.edu.comsats.csc418;

public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    // Personal formula for SP23-BSE-143 (N = 143):
    // K = (143 mod 9) + 2 = 8 + 2 = 10, C = 143 mod 13 = 0
    // score(x) = x * 10 + 0
    public int score(int x) {
        return x * 10;
    }

    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return a / b;
    }
}
