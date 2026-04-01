import java.util.Scanner;

class posnegzero {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Lets check num is +ve or -ve or 0 ");
        System.out.print("Please enter your number : ");
        int num = input.nextInt();

        if (num>0) {
            System.out.println("Num is positive");
        } else if (num<0) {
            System.out.println("Num is Negetive");
        }else {
            System.out.println("Num is Zero");
        }
    }
}
