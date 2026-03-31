import java.util.Scanner;

public class test_cong {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Nhập số thứ nhất: ");
        double a = scanner.nextDouble();
        
        System.out.print("Nhập số thứ hai: ");
        double b = scanner.nextDouble();
        
        double tong = a + b;
        
        System.out.println("Tổng của " + a + " và " + b + " là: " + tong);
        
        scanner.close();
    }
}
