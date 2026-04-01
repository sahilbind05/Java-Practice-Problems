import java.util.Scanner;

class Arithmatic {
    public static void main(string[] args){
        Scanner input = new Scanner(System.in);
                System.out.println("welcome to airthmetic calculator\n");
                System.out.println("Please enter first number :");
                int first = input.nextInt();
                System.out.println("Now,please enter second number:");
                int second = input.nextInt();

                int add = first + second;
                int sub = first - second;
                int mul = first * second;
                int div = first / second;
                int mod = first % second;

                System.out.println("Addition is :" + add );
                System.out.println("Subtraction is :" + sub );
                System.out.println("Multiply is :" + mul );
                System.out.println("Division is :" + div );
                System.out.println("Modules is :" + mod );



    }
}