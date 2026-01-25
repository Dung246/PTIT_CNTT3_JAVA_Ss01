import java.util.Scanner;

public class B6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập số thứ tự của sách trong hệ thống: ");
        int stt = scanner.nextInt();

        int shelves= (stt - 1) / 25 + 1;
        int position = (stt - 1) % 25 + 1;

        String area = shelves <= 10 ? "Khu Cận (Gần cửa)" : "Khu Viễn";

        System.out.println("\n--- THÔNG TIN ĐỊNH VỊ ---");
        System.out.println("Sách số: " + stt);
        System.out.println("Địa chỉ: Kệ " + shelves + " - Vị trí " + position);
        System.out.println("Phân khu: " + area);

        scanner.close();
    }
}
