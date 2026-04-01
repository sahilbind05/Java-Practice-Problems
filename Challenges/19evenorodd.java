import java.util.Scanner;

class evenorodd {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Lets check even or odd");
        System.out.print("Enter the num you want to check: ");

        int num = input.nextInt();

        if ((num&1) == 0) {
            System.out.println("Num is even");
        }else{
            System.out.println("Num is Odd");
        }
    }
}