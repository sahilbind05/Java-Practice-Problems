import java.util.Scanner;

class fibonacci {
public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.println("welcome to fibonacci series  ");
    System.out.print("Plese enter the number up to the series you want ");
    int num = input.nextInt();
    System.out.println("Here is the Fibonacci series ");
    printFibonacci(num);

}
    public static void printFibonacci (int num ){
        if (num < 0) return;
        System.out.print("0 ");
        if (num ==0) return;
        System.out.println("1 ");
            
        int first =0 ,  second = 1 ;
        while (first+ second<= num ) {
            int third = second+first;
            System.out.print(third +" ");
            first=second;
            second= third;
            
        }
    }   
}