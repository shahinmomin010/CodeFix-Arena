
public class Calculator {

    public static int divide(int a, int b) {

        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }

        System.out.println("Bug resolved");
        return a / b;
    }

    public static void main(String[] args) {
        System.out.println("10 / 2 = " + divide(10, 2));
    }
}

