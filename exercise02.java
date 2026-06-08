import java.util.Scanner;

public class exercise02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. ユーザーからの入力 (Nhập từ người dùng)
        System.out.print("Nhập một số nguyên từ 1 đến 7: ");
        int day = scanner.nextInt();

        // 2. switch-case 文による曜日判定 (Phân loại thứ trong tuần bằng switch-case)
        switch (day) {
            case 1:
                System.out.println("Chủ nhật");
                break;
            case 2:
                System.out.println("Thứ hai");
                break;
            case 3:
                System.out.println("Thứ ba");
                break;
            case 4:
                System.out.println("Thứ tư");
                break;
            case 5:
                System.out.println("Thứ năm");
                break;
            case 6:
                System.out.println("Thứ sáu");
                break;
            case 7:
                System.out.println("Thứ bảy");
                break;
            default:
                // 1～7以外の入力に対するエラーメッセージ (Thông báo lỗi cho trường hợp ngoài phạm vi 1-7)
                System.out.println("Số nhập vào không hợp lệ");
                break;
        }

        scanner.close();
    }
}