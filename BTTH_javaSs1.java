import java.util.Scanner;

public class LibraryManager {

    public static void main(String[] args) {

        int bookID;
        String title;
        double price;
        int quantity;
        boolean isAvailable;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập mã sách: ");
        bookID = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Nhập tên sách: ");
        title = scanner.nextLine();

        System.out.print("Nhập giá nhập: ");
        price = scanner.nextDouble();

        System.out.print("Nhập số lượng: ");
        quantity = scanner.nextInt();

        System.out.print("Sách còn bán (true/false): ");
        isAvailable = scanner.nextBoolean();

        double totalValue = price * quantity;
        boolean isLargeStock = quantity > 100;
        boolean canBorrow = isAvailable && quantity > 0;

        System.out.println("\n===== BÁO CÁO TÌNH TRẠNG SÁCH =====");
        System.out.printf("Mã sách       : %d%n", bookID);
        System.out.printf("Tên sách      : %s%n", title);
        System.out.printf("Giá nhập      : %.2f%n", price);
        System.out.printf("Số lượng      : %d%n", quantity);
        System.out.printf("Tổng giá trị  : %.2f%n", totalValue);
        System.out.printf("Trạng thái kho: %s%n", isAvailable ? "Còn hàng" : "Hết hàng");
        System.out.printf("Kho lớn       : %s%n", isLargeStock ? "Có" : "Không");
        System.out.printf("Có thể mượn   : %s%n", canBorrow ? "Có" : "Không");

        scanner.close();
    }
}
