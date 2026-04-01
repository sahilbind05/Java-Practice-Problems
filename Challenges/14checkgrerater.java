import java.util.Scanner;

class checkgrerater {
    public static void main(String [] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Lets compare the nums");
        System.out.print("Enter the 1st NUM ");
        int num1=input.nextInt();
        System.out.print("Enter the 2nd NUM ");
        int num2= input.nextInt();
        System.out.print("Enter the 3rd NUM ");
        int num3= input.nextInt();


        if (num1>=num2 && num1>=num3) {
            System.out.println(num1+" is Greater");
        }else if (num2>=num1 && num2>=num3){
            System.out.println(num2+" is Greater");
        }else {
            System.out.println(num3+" is Greater");
        }
    }
}
