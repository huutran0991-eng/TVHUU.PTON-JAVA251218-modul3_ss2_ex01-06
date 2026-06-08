
import java.util.Scanner;

public class exercise04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int age = -1; // 初期値として負の数を設定 (Khởi tạo biến với số âm)
        boolean isValid = false; // 正しく入力されたかどうかのフラグ (Cờ đánh dấu đã nhập đúng chưa)

        // 正しく入力されるまでループ (Lặp đến khi nhập đúng)
        while (!isValid) {
            System.out.print("Vui lòng nhập tuổi của bạn: ");

            // 数字かどうかを判定 (Kiểm tra xem có phải là số hay không)
            if (scanner.hasNextInt()) {
                age = scanner.nextInt();

                // 0より大きいかどうかの判定 (Kiểm tra xem có lớn hơn 0 hay không)
                if (age > 0) {
                    isValid = true; // 正しい値なのでフラグをtrueに (Dữ liệu đúng nên đặt cờ là true)
                } else {
                    System.out.println("Vui lòng nhập vào một số nguyên và lớn hơn 0");
                }
            } else {
                // 数字以外が入力された場合 (Trường hợp nhập vào không phải là số)
                System.out.println("Vui lòng nhập vào một số nguyên và lớn hơn 0");
                scanner.next(); // 不正な入力をスキップする (Bỏ qua dữ liệu nhập sai)
            }
        }

        System.out.println("Tuổi của bạn là " + age + " !");
        scanner.close();
    }
}