import java.util.Scanner;

class onlyoddsum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Lets add odds num");
        System.out.print("Enter the limit you want to add: ");
        int num = input.nextInt();
        int sum = oodAddition(num);
        System.out.println("Odd sum till "+ num+" is "+sum);
    }
    public static int oodAddition (int num){
        int sum = 0;
        int i = 1;
        while (i <= num){
            sum = sum +i;
            i +=2 ;
        }
        return sum;
    }
    
}