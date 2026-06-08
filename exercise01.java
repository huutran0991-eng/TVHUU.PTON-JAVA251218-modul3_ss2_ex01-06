import java.util.Scanner;

public class exercise01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. ユーザーからの入力 (Nhập từ người dùng)
        System.out.print("Nhập một số nguyên n: ");
        int n = scanner.nextInt();

        // 2. 判定ロジック (Logic phân loại)
        if (n == 0) {
            // 例外ケースの判定 (Kiểm tra trường hợp ngoại lệ)
            System.out.println("Số không phải chẵn cũng không phải lẻ");
        } else if (n % 2 == 0) {
            // 偶数の判定 (Kiểm tra số chẵn)
            System.out.println("Số " + n + " là số chẵn");
        } else {
            // 残りはすべて奇数 (Còn lại đều là số lẻ)
            System.out.println("Số " + n + " là số lẻ");
        }

        scanner.close();
    }
}
