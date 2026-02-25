import java.util.Scanner;

public class Cau3 {
    public static void main(String[] args) {
        int n;
        Scanner input = new Scanner(System.in);
        n = input.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap so thu " + (i + 1) + ": ");
            arr[i] = input.nextInt();
        }
        int k = 0;
        int[] arr2 = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 100) {
                arr2[k] = arr[i];
                k++;
            }
        }
        for (int i = 0; i < k; i++) {

        }
        for (int i = 0; i < k; i++) {
            System.out.print(arr2[i] + " ");
        }
    }
}