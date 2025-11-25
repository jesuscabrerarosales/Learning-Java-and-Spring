public class Strings {
    public static void main(String[] args) {
        String greeting = "Hello, World!";
        String name = "Alice";

        // Concatenation
        String message = greeting + " My name is " + name + ".";
        System.out.println(message);

        // Length
        System.out.println("Length of greeting: " + greeting.length());

        // Substring
        String sub = greeting.substring(7, 12);
        System.out.println("Substring: " + sub);

        // Replace
        String newGreeting = greeting.replace("World", "Java");
        System.out.println("Replaced Greeting: " + newGreeting);

        // To Upper Case
        System.out.println("Upper Case: " + greeting.toUpperCase());

        // To Lower Case
        System.out.println("Lower Case: " + greeting.toLowerCase());

        // Trim
        String spacedString = "   Hello, Java!   ";
        System.out.println("Trimmed String: '" + spacedString.trim() + "'");

        // Equals
        System.out.println("Equals 'Hello, World!': " + greeting.equals("Hello, World!"));

        // Trimmed Equals
        System.out.println("Substring: '" + spacedString.substring(2) + "'");

        // Replace Example
        String replacedString = spacedString.replace("Java", "World");
        System.out.println("Replaced String: '" + replacedString + "'");
    }
}
