import java.util.Scanner;

class TriangleArea {

    public static void main(String[] args) {
        Scanner  input = new Scanner(System.in);
        System.out.println("welcome to area calculator");
        System.out.print("Please enter the base of triangle: ");
        double base = input.nextDouble();
        System.out.print("Enter the height of the tiangle: ");
        double height = input.nextDouble();

        double area = base * height/2;

        System.out.println("The area of triangle is :" +area);



    }
}
