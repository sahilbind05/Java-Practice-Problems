import java.util.Scanner;

class checkprime {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Lets check the num is prime or not \n");
        System.out.print("Please enter the num : ");
        int num = input.nextInt();
        boolean prime = isprime(num);
        if (prime) {
            System.out.println("Your num is prime");
        }else{
            System.out.println("your num is not prime ");
        }

    }
    public static boolean isprime (int num){
        int i = 2;
        while (i<num) {
           if ( num %1 ==0){
            return false;       
           }
            i++;
        }
        return true;

    }

}
