import java.util.Scanner;

class InsertionSort {
    int n;
    int[] arr;
    Scanner sc = new Scanner(System.in);

    // Constructor
    InsertionSort(int size) {
        n = size;
        arr = new int[n];
    }

    void inarray() {
        for (int i = 0; i < n; i++) {
            System.out.println("Enter a number for sorting:");
            arr[i] = sc.nextInt();
        }
    }

    void sort() {
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    void display() {
        System.out.println("Sorted insertion array:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}

public class InsertSortProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size of array:");
        int size = sc.nextInt();

        InsertionSort is = new InsertionSort(size);
        is.inarray();
        is.sort();
        is.display();
    }
}
