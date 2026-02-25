import java.util.Scanner;

public class Cau2_2 {
    public static void main(String[] args) {
        int n;
        int index = 0;
        int even =0;
        int odd =0;
        Scanner input = new Scanner(System.in);
        System.out.print("Nhap so luong phan tu cua mang: ");
        n = input.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap so thu " + (i + 1) + ": ");
            arr[i] = input.nextInt();
        }
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] % 2 == 0) {
                    int  temp = arr[j];
                    arr[j] = arr[i];
                    arr[i] = temp;
                }
            }
        }
        for (int i = 0; i < n-1; i++) {
            if (arr[i] % 2 != 0 && arr[i+1] % 2 != 0) {
                for (int j = i+1; j < n; j++) {
                    if(arr[i] < arr[j]) {
                        int temp = arr[i+1];
                        arr[i+1] = arr[i];
                        arr[i] = temp;
                    }
                }
            }
        }
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
