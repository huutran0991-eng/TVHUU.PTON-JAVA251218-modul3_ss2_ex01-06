import java.util.Scanner;

public class exercise06 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập một số nguyên N: ");
        int n = scanner.nextInt();

        // 1. Chuyển số âm thành số dương
        int number = Math.abs(n);
        int originalNumber = number; // Lưu giá trị gốc để hiển thị
        int sum = 0;

        // 2. Sử dụng vòng lặp để tách chữ số
        while (number > 0) {
            int digit = number % 10; // Lấy chữ số cuối cùng
            sum += digit;            // Cộng vào tổng
            number /= 10;            // Loại bỏ chữ số cuối cùng
        }

        // 3. Hiển thị kết quả
        System.out.println("Tổng các chữ số của " + originalNumber + " là: " + sum);

        scanner.close();
    }
}