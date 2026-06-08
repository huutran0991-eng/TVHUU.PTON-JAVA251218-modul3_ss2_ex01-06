
import java.util.Scanner;

public class exercise03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập một số nguyên dương N: ");
        int n = scanner.nextInt();

        // 1. バリデーションチェック (Kiểm tra tính hợp lệ)
        if (n <= 0) {
            System.out.println("Số nhập vào không hợp lệ");
        } else {
            // 2. 合計用の変数を初期化 (Khởi tạo biến lưu trữ tổng)
            int sum = 0;

            // 3. forループによる加算 (Cộng dồn bằng vòng lặp for)
            for (int i = 1; i <= n; i++) {
                sum += i; // sum = sum + i と同じ意味
            }

            // 4. 結果の出力 (Xuất kết quả)
            System.out.println("Tổng các số từ 1 đến " + n + " là: " + sum);
        }

        scanner.close();
    }
}