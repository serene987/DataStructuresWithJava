import java.util.Scanner;

class SelectionSort {
    int n;
    int[] arr;
    Scanner sc = new Scanner(System.in);

    // Constructor
    SelectionSort(int size) {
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
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            // Swap
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
    }

    void display() {
        System.out.println("Sorted selection array:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}

public class SelectionSortProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size of array:");
        int size = sc.nextInt();

        SelectionSort ss = new SelectionSort(size);
        ss.inarray();
        ss.sort();
        ss.display();
    }
}
