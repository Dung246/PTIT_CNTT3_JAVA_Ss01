public class B3 {
    public static void main(String[] args) {
        String book1 = "Java Basic";
        String book2 = "Python";

        System.out.println(
                "Trước thay đổi: Book1 = " + book1 + ", Book2 = " + book2
        );

        /*
         * Trong Java:
         * - book1 và book2 là biến tham chiếu, được lưu trên STACK
         * - Các chuỗi "Java Basic" và "Python Intro" là object String,
         *   được lưu trên HEAP (String Pool)
         */
        String temp = book1;
        /*
         * temp (STACK) trỏ tới cùng object trên HEAP với book1
         * HEAP không tạo chuỗi mới, chỉ thêm 1 tham chiếu
         */
        book1 = book2;
        /*
         * book1 (STACK) đổi tham chiếu sang object "Python Intro" trên HEAP
         */
        book2 = temp;
        /*
         * book2 (STACK) trỏ lại object "Java Basic" trên HEAP
         * => Hoán đổi hoàn tất
         */
        System.out.println(
                "Sau khi hoán đổi: Book1 = " + book1 + ", Book2 = " + book2
        );
    }
}
