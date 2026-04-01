import java.util.Scanner;

class maltiplicationtable {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Lets make Maltiplicaton Table\n");
        System.out.print("Please enter the number: ");
        int num = input.nextInt();
        printMultiplication(num);
    }
    public static void printMultiplication (int num) {
        int i = 1;
        while (i<=10) {
            System.out.println(num+" X "+i+" = "+(num*i));
            i++;
        }

    }

    }

