public class Main {

    public static void main(String[] args) {

        // Task 1
        System.out.println("Task 1 (Sum of squares): " + sumSquares(4));

        // Task 2
        int[] arr = {1, 2, 3, 4};
        System.out.println("Task 2 (Sum of array): " + sumArray(arr, arr.length));

        // Task 3
        System.out.println("Task 3 (Sum of powers): " + sumPowers(4, 3));

        // Task 4
        System.out.print("Task 4 (Reverse): ");
        reversePrint(3);
    }

    // Task 1

    public static int sumSquares(int n) {
        if (n == 1) return 1;
        return n * n + sumSquares(n - 1);
    }

    // Task 2

    public static int sumArray(int[] arr, int n) {
        if (n == 0) return 0;
        return arr[n - 1] + sumArray(arr, n - 1);
    }

    // Task 3

    public static int sumPowers(int b, int n) {
        if (n == 0) return 1;
        return power(b, n) + sumPowers(b, n - 1);
    }

    // Task 3
    public static int power(int b, int n) {
        if (n == 0) return 1;
        return b * power(b, n - 1);
    }

    // Task 4

    public static void reversePrint(int n) {
        if (n == 0) return;
        System.out.print(n + " ");
        reversePrint(n - 1);
    }
}