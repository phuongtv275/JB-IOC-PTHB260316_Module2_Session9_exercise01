import model.Rectangle;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Nhập thông tin hình chữ nhật:");

        System.out.print("Nhập chiều rộng (width): ");
        double w = scanner.nextDouble();

        System.out.print("Nhập chiều cao (height): ");
        double h = scanner.nextDouble();

        Rectangle r = new Rectangle(w, h);

        System.out.println();
        r.printInfo();

        scanner.close();
    }
}
