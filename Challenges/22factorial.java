import java.util.Scanner;

class factorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to factorial calculator \n");
        System.out.print("Enter the num : ");
        int num = input.nextInt();
        long fact =factorialSum(num);
        System.out.println("Factorial is "+fact);
    
    }
    public static long factorialSum (int num){
         if (num<2 ) {
            return 1;
         }
         long fact =1;
         int i = 2 ;
         while (i<=num) {
            fact = fact *i;
            i++;
             }
            return fact;
    }
}
