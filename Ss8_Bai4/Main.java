package Ss8_Bai4;

public class Main {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(3, 4);
        Rectangle r2 = new Rectangle(5, 2);
        Rectangle r3 = new Rectangle(4.5, 3.5);

        // In thông tin từng hình
        System.out.println(r1);
        System.out.println(r2);
        System.out.println(r3);

        // Tìm diện tích lớn nhất
        double maxArea = Math.max(r1.getArea(), Math.max(r2.getArea(), r3.getArea()));

        System.out.println("\nDiện tích lớn nhất: " + maxArea);

        // Kiểm tra hình nào có diện tích lớn nhất
        if (r1.getArea() == maxArea) {
            System.out.println("Hình có diện tích lớn nhất: " + r1);
        }
        if (r2.getArea() == maxArea) {
            System.out.println("Hình có diện tích lớn nhất: " + r2);
        }
        if (r3.getArea() == maxArea) {
            System.out.println("Hình có diện tích lớn nhất: " + r3);
        }
    }
}
