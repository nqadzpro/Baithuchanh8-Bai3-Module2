import java.util.Scanner;
public class ChenPhanTu {
    public static void main(String[] args) {
        int[] arr = {10, 3, 5, 8, 9};
        Scanner input = new Scanner(System.in);
        System.out.print("Nhập số muốn thêm: ");
        int x = input.nextInt();
        System.out.print("Nhập vị trí muốn thêm: ");
        int viTri = input.nextInt();
        if (viTri <= -1 || viTri >= arr.length - 1) {
            System.out.println("Không chèn được phần tử vào mảng");
            return;
        }
        int[] newArr = new int[arr.length + 1];
        for (int i=0; i < viTri; i++) {
            newArr[i] = arr[i];
        }
        newArr[viTri] = x;
        for (int i=viTri; i < arr.length; i++) {
            newArr[i+1] = arr[i];
        }
        System.out.println("Mảng mới: ");
        for (int value : newArr) {
            System.out.print(value + " ");
        }
    }
}