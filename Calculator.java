public class Calculator {

    // adding
    static int add(int a, int b) {
        return a + b;
    }

    // multiplying
    static int multiply(int a, int b) {
        return a * b;
    }

    // squaring
    static int square(int a) {
        return a * a;
    }

    public static void main(String[] args) {

        int output1 = square(add(multiply(3, 4), multiply(5, 7)));
        System.out.println("Result of (3 * 4 + 5 * 7)^2\t= " + output1);

        int output2 = add(square(add(4, 7)), square(add(8, 3)));
        System.out.println("Result of (4 + 7)^2 + (8 + 3)^2\t= " + output2);
    }
}
