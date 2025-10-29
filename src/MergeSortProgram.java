import java.util.Scanner;

class MergeArrays {
    int n1, n2;
    int[] arr1, arr2, output;
    Scanner sc = new Scanner(System.in);

    // Constructor
    MergeArrays(int size1, int size2) {
        n1 = size1;
        n2 = size2;
        arr1 = new int[n1];
        arr2 = new int[n2];
        output = new int[n1 + n2];
    }

    void inputArrays() {
        System.out.println("Enter elements for first (random) array:");
        for (int i = 0; i < n1; i++) {
            arr1[i] = sc.nextInt();
        }

        System.out.println("Enter elements for second (strictly ascending) array:");
        for (int i = 0; i < n2; i++) {
            arr2[i] = sc.nextInt();
        }
    }

    void mergeProcess() {
        int i = 0, j = 0, k = 0;

        while (i < n1 && j < n2) {
            if (arr1[i] <= arr2[j]) {
                output[k++] = arr1[i++];
            } else {
                output[k++] = arr2[j++];
            }
        }

        // If first array has remaining elements
        while (i < n1) {
            output[k++] = arr1[i++];
        }

        // If second array has remaining elements
        while (j < n2) {
            output[k++] = arr2[j++];
        }
    }

    void display() {
        System.out.println("Output array after comparison process:");
        for (int i = 0; i < (n1 + n2); i++) {
            System.out.print(output[i] + " ");
        }
        System.out.println();
    }
}

public class MergeSortProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String choice;
        System.out.println("\n--- Merge Arrays Program ---");
        do {
            System.out.println("Enter size of first (random) array:");
            int size1 = sc.nextInt();

            System.out.println("Enter size of second (ascending) array:");
            int size2 = sc.nextInt();

            MergeArrays ma = new MergeArrays(size1, size2);
            ma.inputArrays();
            ma.mergeProcess();
            ma.display();

            System.out.println("\nEnter Q to quit or any other key to continue:");
            choice = sc.next();
        } while (!choice.equalsIgnoreCase("Q"));

        sc.close();
        System.out.println("Program exited.");
    }
}
