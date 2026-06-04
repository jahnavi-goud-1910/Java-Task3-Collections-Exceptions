import java.util.*;

// Custom Exception
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

public class StudentManagement {

    public static void validateAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above.");
        }
    }

    public static void main(String[] args) {

        // ArrayList
        ArrayList<String> students = new ArrayList<>();
        students.add("Rahul");
        students.add("Priya");
        students.add("Rahul");

        // HashSet
        HashSet<String> uniqueStudents = new HashSet<>(students);

        // HashMap
        HashMap<Integer, String> studentMap = new HashMap<>();
        studentMap.put(101, "Rahul");
        studentMap.put(102, "Priya");

        System.out.println("ArrayList:");
        System.out.println(students);

        System.out.println("\nHashSet:");
        System.out.println(uniqueStudents);

        System.out.println("\nHashMap:");
        for (Map.Entry<Integer, String> entry : studentMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // Try-Catch Example
        try {
            int result = 10 / 0;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("\nException Caught: " + e.getMessage());
        }

        // Custom Exception Example
        try {
            validateAge(16);
        } catch (InvalidAgeException e) {
            System.out.println("Custom Exception: " + e.getMessage());
        }
    }
}