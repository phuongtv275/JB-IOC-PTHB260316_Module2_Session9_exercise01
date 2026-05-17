package model;

public class Rectangle {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getArea() {
        return width * height;
    }

    public double getPerimeter() {
        return (width + height) * 2;
    }

    public void printInfo() {
        System.out.println("--- THÔNG TIN HÌNH CHỮ NHẬT ---");
        System.out.println("Chiều rộng (Width) : " + width);
        System.out.println("Chiều cao (Height) : " + height);
        System.out.println("Diện tích (Area)   : " + getArea());
        System.out.println("Chu vi (Perimeter) : " + getPerimeter());
        System.out.println("-------------------------------");
    }
}
