/***************************************************************
 * Name: Michelle Cruz
 * Date: May 10, 2026
 * Assignment: Project 3.2 - Arrays and Lists
 *
 * Main application class.
 * This program demonstrates calculator memory using a single value
 * and a collection of up to 10 integer values.
 ***************************************************************/

import java.util.ArrayList;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double memoryValue = 0;
        ArrayList<Integer> memoryList = new ArrayList<Integer>();

        int choice = 0;

        System.out.println("Michelle Cruz - Project Week 3 - Arrays and Lists");
        System.out.println("Welcome to my calculator memory program.");
        System.out.println("This program lets you store one value and a list of up to 10 integer values.");
        System.out.println();

        while (choice != 11) {
            System.out.println("Memory Menu");
            System.out.println("1. Store/replace single memory value");
            System.out.println("2. Retrieve single memory value");
            System.out.println("3. Clear single memory value");
            System.out.println("4. Add integer value to list memory");
            System.out.println("5. Display all list values");
            System.out.println("6. Display count of list values");
            System.out.println("7. Remove a value from list memory");
            System.out.println("8. Display sum of list values");
            System.out.println("9. Display average of list values");
            System.out.println("10. Display difference of first and last list value");
            System.out.println("11. Quit");
            System.out.print("Please select an option: ");
            choice = input.nextInt();

            System.out.println();

            if (choice == 1) {
                System.out.print("Enter a value to store in memory: ");
                memoryValue = input.nextDouble();
                System.out.println("Memory value has been stored.");

            } else if (choice == 2) {
                System.out.println("Current memory value: " + memoryValue);

            } else if (choice == 3) {
                memoryValue = 0;
                System.out.println("Memory value has been cleared.");

            } else if (choice == 4) {
                if (memoryList.size() < 10) {
                    System.out.print("Enter an integer value to add to list memory: ");
                    int value = input.nextInt();
                    memoryList.add(value);
                    System.out.println("Value added to list memory.");
                } else {
                    System.out.println("List memory is full. It can only hold 10 values.");
                }

            } else if (choice == 5) {
                displayValues(memoryList);

            } else if (choice == 6) {
                System.out.println("Count of values stored: " + memoryList.size());

            } else if (choice == 7) {
                System.out.print("Enter the value you want to remove: ");
                int value = input.nextInt();

                if (memoryList.remove(Integer.valueOf(value))) {
                    System.out.println("Value removed from list memory.");
                } else {
                    System.out.println("Value was not found in list memory.");
                }

            } else if (choice == 8) {
                System.out.println("Sum of list values: " + getSum(memoryList));

            } else if (choice == 9) {
                if (memoryList.size() > 0) {
                    System.out.printf("Average of list values: %.2f%n", getAverage(memoryList));
                } else {
                    System.out.println("No values are stored in list memory.");
                }

            } else if (choice == 10) {
                if (memoryList.size() >= 2) {
                    int difference = memoryList.get(0) - memoryList.get(memoryList.size() - 1);
                    System.out.println("Difference of first and last value: " + difference);
                } else {
                    System.out.println("At least two values are needed for this calculation.");
                }

            } else if (choice == 11) {
                System.out.println("Thank you for using my calculator memory program.");

            } else {
                System.out.println("Invalid option. Please try again.");
            }

            System.out.println();
        }

        input.close();
    }

    public static void displayValues(ArrayList<Integer> values) {
        if (values.size() == 0) {
            System.out.println("No values are stored in list memory.");
        } else {
            System.out.println("Values stored in list memory:");
            for (int i = 0; i < values.size(); i++) {
                System.out.println("Index " + i + ": " + values.get(i));
            }
        }
    }

    public static int getSum(ArrayList<Integer> values) {
        int total = 0;

        for (int value : values) {
            total += value;
        }

        return total;
    }

    public static double getAverage(ArrayList<Integer> values) {
        return (double) getSum(values) / values.size();
    }
}