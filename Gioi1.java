import java.util.Scanner;
public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Nhap so nguyen N: ");
    int n = scanner.nextInt();
    if (n < 0) {
        n = -n;
    }

    int tong = 0;
    int tempN = n;
    while (tempN > 0) {
        int digit = tempN % 10;
            tong += digit;
            tempN = tempN / 10;
        }
    System.out.println("Tong cac chu so la: " + tong);
}
