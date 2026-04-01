import java.util.Scanner;

public class sum {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("welcome to our calculator");
        System.out.print("Plese enter your first number:");
        int firstNum = input.nextInt();
        System.out.print("Now, please enter the second number:");
        int secondNum = input.nextInt();
        int sum = firstNum + secondNum;
        System.out.println(" Sum of your Number is: "  +sum);
    
    }
}