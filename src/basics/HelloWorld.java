package basics;

/**
 * Day 1 Demo Program — Core Java (11 Dec 2026)
 *
 * Demonstrates step-by-step:
 * 1. Class declaration matching the filename (HelloWorld.java)
 * 2. Standard JVM entry point: public static void main(String[] args)
 * 3. Variables and console output
 * 4. A simple loop
 * 5. Calling a method on an object (how classes talk to each other)
 */
public class HelloWorld {

    // Step 1: JVM always starts execution inside main()
    public static void main(String[] args) {

        // Step 2: Store data in typed variables
        String name = "Surya Pratap Shanidilya";
        String goal = "Java Core -> Full Stack -> Google SDE-1";

        // Step 3: Print output to the console
        System.out.println("=========================================");
        System.out.println("JAVA DEV JOURNEY STARTED ON 11DEC 2026");
        System.out.println("Developer : " + name);
        System.out.println("Goal      : " + goal);
        System.out.println("=========================================");

        // Step 4: Run a simple loop (steps 1 to 5)
        for (int step = 1; step <= 5; step++) {
            System.out.println("Progress step -> " + step);
        }

        // Step 5: Create an object of this class and call a helper method
        HelloWorld demo = new HelloWorld();
        demo.printMessage("Compilation (javac) and Execution (JVM) successful!");
    }

    // Helper method called from main()
    void printMessage(String message) {
        System.out.println("[OK] " + message);
    }
}
