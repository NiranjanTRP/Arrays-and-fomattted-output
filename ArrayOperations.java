
import java.util.Scanner;
import java.util.Arrays;

public class ArrayOperations {

    // Method to calculate sum
    static int calculateSum(int[] arr) {
        int sum = 0;
        for (int n : arr) {
            sum += n;
        }
        return sum;
    }

    // Method to calculate average
    static double calculateAverage(int[] arr) {
        return (double) calculateSum(arr) / arr.length;
    }

    // Method to find largest number
    static int findLargest(int[] arr) {
        int largest = arr[0];
        for (int n : arr) {
            if (n > largest) {
                largest = n;
            }
        }
        return largest;
    }

    // Method to find smallest number
    static int findSmallest(int[] arr) {
        int smallest = arr[0];
        for (int n : arr) {
            if (n < smallest) {
                smallest = n;
            }
        }
        return smallest;
    }

    // Method to sort array
    static void sortArray(int[] arr) {
        Arrays.sort(arr);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int size = sc.nextInt();

        if (size <= 0) {
            System.out.println("Empty list! No calculations possible.");
            sc.close();
            return;
        }

        int[] arr = new int[size];

        System.out.println("Enter " + size + " numbers:");

        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("\n-------- ARRAY RESULTS --------");

        System.out.printf("%-15s : %d%n", "Sum", calculateSum(arr));
        System.out.printf("%-15s : %.2f%n", "Average", calculateAverage(arr));
        System.out.printf("%-15s : %d%n", "Largest", findLargest(arr));
        System.out.printf("%-15s : %d%n", "Smallest", findSmallest(arr));

        sortArray(arr);

        System.out.printf("%-15s : %s%n", "Sorted Values",
                Arrays.toString(arr));

        sc.close();
    }
}
