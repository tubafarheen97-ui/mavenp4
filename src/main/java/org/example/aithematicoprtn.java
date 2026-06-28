package org.example;

 public class aithematicoprtn {
    public static void main(String[] args) {
        // Initializing test variables
        int a = 15;
        int b = 4;

        // 1. Addition (+)
        int sum = a + b;
        System.out.println("Addition (a + b) = " + sum);

        // 2. Subtraction (-)
        int difference = a - b;
        System.out.println("Subtraction (a - b) = " + difference);

        // 3. Multiplication (*)
        int product = a * b;
        System.out.println("Multiplication (a * b) = " + product);

        // 4. Division (/)
        // Note: This performs integer division because both 'a' and 'b' are integers.
        int quotient = a / b;
        System.out.println("Integer Division (a / b) = " + quotient);

        // To get a decimal value from division, at least one operand must be a double or float.
        double preciseQuotient = (double) a / b;
        System.out.println("Decimal Division ((double) a / b) = " + preciseQuotient);

        // 5. Modulus (%)
        // This returns the remainder left over after division.
        int remainder = a % b;
        System.out.println("Modulus/Remainder (a % b) = " + remainder);

        // 6. Unary Operators (Increment / Decrement)
        int c = 10;
        c++; // Increments c by 1 (c is now 11)
        System.out.println("After Increment (c++) = " + c);

        c--; // Decrements c by 1 (c goes back to 10)
        System.out.println("After Decrement (c--) = " + c);
    }
}

