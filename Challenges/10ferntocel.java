import java.util.Scanner;

class ferntocel {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the value of of fehnahite : ");
        float fer = input.nextFloat();

        double cel = (fer-32)*5/9;
        System.out.println("The value of celcius is :"+cel);
    }
}