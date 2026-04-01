import java.util.Scanner;

class sumofdigit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(" Welcome to sum of digit \n");
        System.out.print("Please enter the num : ");
        int num = input.nextInt();
        int sum = sumOfDigit(num);
        System.out.println("Sum of all digits is "+sum);

    }
    public static int sumOfDigit(int num ){
        int sum = 0;
        while (num>0){
            sum = sum + num %10;
            num = num / 10;
        }
        return sum;
    }
}
