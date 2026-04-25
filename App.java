/**
 * Frank
 * April 25, 2026
 * SDC230 Project - Phase 3: Arrays and Lists (Memory Functions)
 * This application implements the Memory features for the calculator project
 * using a single memory value and a collection of up to 10 integers.
 */

import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double singleMemory = 0;
        boolean hasSingleMemory = false;
        ArrayList<Integer> numberCollection = new ArrayList<>();

        // Header - Screenshot #1
        System.out.println("Frank - Week 3 Project: Memory Functions\n");

        // Welcome Message - Screenshot #2
        System.out.println("Welcome to the Calculator Memory System!");
        System.out.println("You can store a single value in memory or up to 10 integers in a collection.");
        System.out.println("Use the menu below to manage memory.\n");

        boolean running = true;

        while (running) {
            printMenu();
            System.out.print("Enter your choice: ");
            int choice = getValidIntInput(scanner);

            switch (choice) {
                case 1: // Store single value
                    System.out.print("Enter the value to store in single memory: ");
                    singleMemory = scanner.nextDouble();
                    hasSingleMemory = true;
                    System.out.println("✅ Value stored in single memory.");
                    break;

                case 2: // Retrieve single value
                    if (hasSingleMemory) {
                        System.out.println("Single memory value: " + singleMemory);
                    } else {
                        System.out.println("No value currently stored in single memory.");
                    }
                    break;

                case 3: // Clear single value
                    hasSingleMemory = false;
                    System.out.println("Single memory has been cleared.");
                    break;

                case 4: // Replace single value
                    System.out.print("Enter new value for single memory: ");
                    singleMemory = scanner.nextDouble();
                    hasSingleMemory = true;
                    System.out.println("✅ Single memory value replaced.");
                    break;

                case 5: // Add to collection
                    if (numberCollection.size() < 10) {
                        System.out.print("Enter integer to add to collection: ");
                        int num = scanner.nextInt();
                        numberCollection.add(num);
                        System.out.println("✅ Value added to collection.");
                    } else {
                        System.out.println("Collection is full (maximum 10 values).");
                    }
                    break;

                case 6: // Display collection
                    if (numberCollection.isEmpty()) {
                        System.out.println("Collection is currently empty.");
                    } else {
                        System.out.println("Collection values: " + numberCollection);
                    }
                    break;

                case 7: // Count
                    System.out.println("Number of values in collection: " + numberCollection.size());
                    break;

                case 8: // Remove value
                    if (numberCollection.isEmpty()) {
                        System.out.println("Collection is empty.");
                    } else {
                        System.out.print("Enter the value to remove: ");
                        int val = scanner.nextInt();
                        if (numberCollection.remove(Integer.valueOf(val))) {
                            System.out.println("✅ Value removed from collection.");
                        } else {
                            System.out.println("Value not found in collection.");
                        }
                    }
                    break;

                case 9: // Sum
                    if (numberCollection.isEmpty()) {
                        System.out.println("Collection is empty.");
                    } else {
                        int sum = 0;
                        for (int n : numberCollection) sum += n;
                        System.out.println("Sum of collection: " + sum);
                    }
                    break;

                case 10: // Average
                    if (numberCollection.isEmpty()) {
                        System.out.println("Collection is empty.");
                    } else {
                        double avg = numberCollection.stream().mapToInt(Integer::intValue).average().getAsDouble();
                        System.out.printf("Average of collection: %.2f\n", avg);
                    }
                    break;

                case 11: // Difference first - last
                    if (numberCollection.size() < 2) {
                        System.out.println("Need at least 2 values to calculate difference.");
                    } else {
                        int diff = numberCollection.get(0) - numberCollection.get(numberCollection.size() - 1);
                        System.out.println("Difference (first - last): " + diff);
                    }
                    break;

                case 12: // Quit
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 12.");
            }
            System.out.println();
        }

        // Closing message - Screenshot #3
        System.out.println("Thank you for using the Calculator Memory System!");
        System.out.println("Goodbye!");

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("=== MEMORY MENU ===");
        System.out.println("1.  Store single value");
        System.out.println("2.  Retrieve single value");
        System.out.println("3.  Clear single value");
        System.out.println("4.  Replace single value");
        System.out.println("5.  Add integer to collection");
        System.out.println("6.  Display all collection values");
        System.out.println("7.  Show count of collection values");
        System.out.println("8.  Remove a value from collection");
        System.out.println("9.  Get sum of collection");
        System.out.println("10. Get average of collection");
        System.out.println("11. Get difference (first - last)");
        System.out.println("12. Quit");
        System.out.println("=".repeat(20));
    }

    // Helper method to safely read integer input
    private static int getValidIntInput(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            scanner.next();
        }
        return scanner.nextInt();
    }
}