package part2_array_handling;

import java.util.NoSuchElementException;
import java.util.Random;
import java.util.Scanner;

public class Part2ArrayHandling {
    private final Scanner input;
    private final Random random = new Random();

    public Part2ArrayHandling(Scanner input) {
        this.input = input;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            new Part2ArrayHandling(input).run();
        } catch (NoSuchElementException endOfInput) {
            System.out.println("\nInput closed.");
        }
    }

    private void run() {
        System.out.println("Part 2.1. Input array");
        int[] entered = inputArray(readLength("How many integers would you like to enter? "));

        System.out.println("\nPart 2.2. Random array");
        System.out.println("Generating values from 0 to 99.");
        int[] generated = randomArray(readLength("How many random integers should be generated? "));

        System.out.println("\nPart 2.3. Print arrays");
        System.out.print("Your array: ");
        printArray(entered);
        System.out.print("Random array: ");
        printArray(generated);

        // Part 2.4 Sum of array elements entered in Part 2.1
        long sum = 0;
        for (int value : entered) {
            sum += value;
        }
        System.out.println("\nPart 2.4. Sum of your array: " + sum);

        // Part 2.5 Largest element in the array generated in Part 2.2
        int largest = generated[0];
        for (int value : generated) {
            if (value > largest) {
                largest = value;
            }
        }
        System.out.println("\nPart 2.5. Largest random value: " + largest);

        System.out.println("\nPart 2.6. Search your array");
        int target = readInt("Enter the integer to search for: ");
        int index = search(entered, target);
        if (index == -1) {
            System.out.println(target + " was not found (index -1).");
        } else {
            System.out.println(target + " was found at index " + index + " (starting at 0).");
        }
    }

    // Part 2.1 Input Array
    public int[] inputArray(int length) {
        int[] result = new int[length];
        for (int i = 0; i < result.length; i++) {
            result[i] = readInt("Enter element " + (i + 1) + ": ");
        }
        return result;
    }

    // Part 2.2 Create an array with random values
    public int[] randomArray(int length) {
        int[] result = new int[length];
        for (int i = 0; i < result.length; i++) {
            result[i] = random.nextInt(100);
        }
        return result;
    }

    // Part 2.3 Print Array
    public static void printArray(int[] values) {
        System.out.print("[");
        for (int i = 0; i < values.length; i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(values[i]);
        }
        System.out.println("]");
    }

    // Part 2.6 Return the first matching index, or -1 if absent
    public static int search(int[] values, int target) {
        for (int i = 0; i < values.length; i++) {
            if (values[i] == target) {
                return i;
            }
        }
        return -1;
    }

    private int readLength(String prompt) {
        int length = readInt(prompt);
        while (length <= 0) {
            System.out.println("Please enter a length greater than zero.");
            length = readInt(prompt);
        }
        return length;
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (input.hasNextInt()) {
                return input.nextInt();
            }
            input.next();
            System.out.println("Please enter a whole number.");
        }
    }
}
