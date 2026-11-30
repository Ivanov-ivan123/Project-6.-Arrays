package part1_arrays;

public class Part1Arrays {
    public static void main(String[] args) {
        // Part 1.1 Array creation and length
        int[] a = new int[10];
        int size = 5;
        int[] values = new int[size];
        int[] arr = {1, 4, 2, 8, 3};
        double[] prices = {2.50, 4.75};
        String[] names = {"Anna", "Mark"};
        char[] grades = {'A', 'B'};
        boolean[] answers = {true, false};

        System.out.println("Part 1.1. Array creation and length");
        System.out.println("Fixed size: " + a.length);
        System.out.println("Size from a variable: " + values.length);
        System.out.println("Literal array length: " + arr.length);
        System.out.printf("First double, String, char and boolean: %.2f, %s, %c, %b%n",
                prices[0], names[0], grades[0], answers[0]);

        // Part 1.2 Set and access elements by index
        System.out.println("\nPart 1.2. Access by index");
        a[4] = 45;
        System.out.println("5th element value: " + a[4]);

        // Part 1.2.3 Invalid index (run with --show-error)
        if (args.length > 0 && args[0].equals("--show-error")) {
            System.out.println("Part 1.2.3. Accessing a[1000]");
            System.out.println(a[1000]);
        }

        // Part 1.3 Traverse the same array with three loop types
        System.out.println("\nPart 1.3. Array traversal");
        System.out.print("for: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.print("\nenhanced for: ");
        for (int value : arr) {
            System.out.print(value + " ");
        }

        System.out.print("\nwhile: ");
        int index = 0;
        while (index < arr.length) {
            System.out.print(arr[index] + " ");
            index++;
        }
        System.out.println();
    }
}
