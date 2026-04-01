import java.util.Scanner;
public class floatadditon {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
            System.out.println("Welcome to floating opration");
            System.out.println("please enter you first decimal number:");
            double first = input.nextDouble();
            System.out.println("Please enter your second decimal number:");
            double second = input.nextDouble(); 

            double add = first + second;
            double sub = first - second;
            double mul = first * second;
            double div = first / second;

            System.out.println("Addition is ="+add);
            System.out.println("Subtraction is ="+sub);
            System.out.println("Multyply id ="+mul);
            System.out.println("Division is ="+div);
        }



        }

