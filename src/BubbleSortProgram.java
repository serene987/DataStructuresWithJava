import java.util.Scanner;

class BubbleSort {
    int n;
    int[] arr;
    Scanner sc = new Scanner(System.in);

    // Constructor
    BubbleSort(int size) {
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
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    void display() {
        System.out.println("Sorted bubble array:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}

public class BubbleSortProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size of array:");
        int size = sc.nextInt();

        BubbleSort bs = new BubbleSort(size);
        bs.inarray();
        bs.sort();
        bs.display();
    }
}
