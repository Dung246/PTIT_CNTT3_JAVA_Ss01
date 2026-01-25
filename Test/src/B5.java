import java.util.Scanner;

public class B5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập mã sách (4 chữ số): ");
        int code = scanner.nextInt();

        System.out.print("Chữ số kiểm tra kỳ vọng: ");
        int expected = scanner.nextInt();

        int thousands = code / 1000;
        int hundreds = (code / 100) % 10;
        int dozens = (code / 10) % 10;
        int units = code % 10;

        int sumOfNumbers = thousands + hundreds + dozens;
        boolean isValid = (sumOfNumbers % 10) == units
                && units == expected;

        System.out.print("Kết quả kiểm tra mã sách: ");
        System.out.println(isValid ? "HỢP LỆ" : "SAI MÃ");

        scanner.close();
    }
}
