import java.util.Scanner;

class Perimeter{
    public static void main (String[]args){

        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to perimeter Calculater");
        System.out.print("Please enter all 4 sides in cms: ");
        double a = input.nextDouble();
        double b = input.nextDouble();
        double c = input.nextDouble();
        double d = input.nextDouble();

        System.out.println("The perimeter is:" +(a+b+c+d)+"cm");




    }

}