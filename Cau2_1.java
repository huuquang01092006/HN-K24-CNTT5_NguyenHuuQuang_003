import java.util.Arrays;
import java.util.Scanner;

public class Cau2_1 {
    public static void main(String[] args) {
        int n;
        int sum = 0;
        int max = 0;
        int index = 0;
        Scanner input = new Scanner(System.in);
        System.out.print("Nhap so luong phan tu cua mang: ");
        n = input.nextInt();
        if (n < 2) {
            System.out.println("So phan tu khong hop le!");
            return;
        }
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap so thu " + (i + 1) + ": ");
            arr[i] = input.nextInt();
        }

        for (int i = 0; i < n-1; i++) {
            sum = arr[i] + arr[i+1];
            if (sum > max) {
                max = sum;
                index = i;
            }
        }

        System.out.println("Cặp số liền kề có tổng lớn nhất:" + arr[index] + "và" + arr[index+1] + "(Tổng:" + max + ")");
    }
}