import java.util.Scanner;

class gradeing {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to grade calculator ");
        System.out.print("Enter the marks you got in %: ");
        float marks = input.nextFloat();

        if (marks >= 90) {
            System.out.println("You got A grade");
        }else if (marks>=75){
            System.out.println("You got B grade");
        }else if (marks>=60){
            System.out.println("You got C grade ");
        }else if (marks>=30){
            System.out.println("You got D grade ");
        }else {
            System.out.println("You are Fail");
        }

    }
}
