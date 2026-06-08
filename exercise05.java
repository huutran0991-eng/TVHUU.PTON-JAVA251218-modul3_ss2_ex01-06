import java.util.Scanner;

public class exercise05{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập một số nguyên từ 1 đến 12 (tháng): ");
        int month = scanner.nextInt();

        // switch-case で日数を判定 (Xác định số ngày bằng switch-case)
        switch (month) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                System.out.println("Tháng " + month + " có 31 ngày.");
                break;
            case 4: case 6: case 9: case 11:
                System.out.println("Tháng " + month + " có 30 ngày.");
                break;
            case 2:
                System.out.println("Tháng 2 có 28 hoặc 29 ngày (năm nhuận).");
                break;
            default:
                // 1～12以外の場合 (Trường hợp ngoài phạm vi 1-12)
                System.out.println("Tháng không hợp lệ.");
                break;
        }

        scanner.close();
    }
}