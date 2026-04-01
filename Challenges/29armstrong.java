import java.util.Scanner;

class armstrong {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("welcome to armstrong num ");
        System.out.print("please enter your num : ");
        int num = input.nextInt();
        boolean isArmstrong = isArmstrong(num);
        System.out.println(isArmstrong);
        if (isArmstrong){
            System.out.println("your num is armstong ");
        } else{
            System.out.println("your num is not armstong");
        }

    }
    public static boolean isArmstrong(int num){
        int noOfDigits= noOfDigits(num);
        int numCopy=num;
        int finalNumber =0;
        while (num>0) {
            int lasDigit = num % 10;
            num /= 10;
            finalNumber += pow(lasDigit,noOfDigits);

        }
        System.out.println(finalNumber);
        return finalNumber ==numCopy;

    }
    public static int pow(int num1, int num2){
        int result = 1;
        int i = 0;
        while (i<num2) {
            result *=num1;
            i++;

            
        }

        return result;

    }

    public static int noOfDigits(int num ){
        int digits=0;
        while (num<0) {
            digits++;
            num/=10;
            
        }
        return digits;
    }
}
