package basics;

/**
 * Simple demo showing the three types of comments in Java.
 */
public class CommentsDemo {

    public static void main(String[] args) {

        // Single-line comment: used for quick notes
        int score = 95;

        // System.out.println("This line is commented out for testing");
        System.out.println("Score: " + score);

        /*
         * Multi-line comment:
         * Useful when explaining something longer
         * or disabling multiple lines at once.
         */
        int total = add(10, 20);
        System.out.println("Total: " + total);
    }

    /**
     * Returns the sum of two integers.
     */
    static int add(int a, int b) {
        return a + b; // returns result back to main
    }
}
