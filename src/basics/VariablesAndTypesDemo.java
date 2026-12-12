package basics;

/**
 * Simple demo covering Java variables and the 8 primitive data types.
 */
public class VariablesAndTypesDemo {

    public static void main(String[] args) {

        // Integer types
        byte smallNum = 100;             // 1 byte (-128 to 127)
        short mediumNum = 30000;         // 2 bytes
        int age = 22;                    // 4 bytes (default for whole numbers)
        long population = 8_000_000_000L; // 8 bytes (needs 'L' at the end)

        // Decimal (floating-point) types
        float price = 99.95f;            // 4 bytes (needs 'f' at the end)
        double pi = 3.14159265359;       // 8 bytes (default for decimals)

        // Character & boolean
        char grade = 'A';                // 2 bytes (single quotes)
        boolean isReady = true;          // true or false

        // Non-primitive (Reference type)
        String name = "Surya";

        System.out.println("Name: " + name + ", Age: " + age + ", Grade: " + grade);
        System.out.println("byte=" + smallNum + ", short=" + mediumNum + ", long=" + population);
        System.out.println("float=" + price + ", double=" + pi + ", ready=" + isReady);
    }
}
