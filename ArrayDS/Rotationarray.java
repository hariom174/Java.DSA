/* Rotate the given array 'a' by k steps, where k is non-negative. */
/* Note:- K can be greater than n as well */


import java.util.Scanner;

public class Rotationarray {

    // Rotates the array to the right by k steps
    static int[] rotate(int[] arr, int k) {
        int n = arr.length;
        k = k % n;
        int[] ans = new int[n];
        int j = 0;

        for (int i = n - k; i < n; i++) {
            ans[j++] = arr[i];
        }

        for (int i = 0; i < n - k; i++) {
            ans[j++] = arr[i];
        }

        return ans;
    }

    // Utility function to print the array
    static void printArray(int[] arr) {
        for (int val : arr) {
            System.out.print(val + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter the size of array: ");
        int n = in.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }

        System.out.print("Enter k: ");
        int k = in.nextInt();

        System.out.println("Original array:");
        printArray(arr);

        int[] ans = rotate(arr, k);

        System.out.println("Array after rotation:");
        printArray(ans);

        in.close(); // Always close the Scanner
    }
}


