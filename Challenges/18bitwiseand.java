import java.util.Scanner;

class bitwiseand {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Showcasing birwise oprators");
        System.out.print("Please enter the first number: ");
        int first = input.nextInt();
        System.out.print("Now enter the second number: ");
        int second = input.nextInt();

        int result = first & second;
        System.out.println("Bitwise AND is "+result);

        int result2 = first | second;
        System.out.println("Bitwise OR is "+result2);

        int result3 = first ^ second;
        System.out.println("Bitwise XOR is "+result3);

        int result4 = ~first;
        System.out.println("The compliment is "+result4);

        int result5 = first<<1;
        System.out.println("left shift num is " +result5);

        int result6 = second>>4;
        System.out.println("right shift is "+result6);

    }
}
