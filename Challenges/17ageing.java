import java.util.Scanner;

class ageing {
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        System.out.println("Lets group everyone age wise");
        System.out.print("Please enter you age: ");
        int age = input.nextInt();

        if (age<13) {
            System.out.println("You are in children group");
        } else if (age<20){
            System.out.println("You are in teen group");
        }else if (age<60){
            System.out.println("You are in Adult group");
        }else {
            System.out.println("You are in senior group");
        }
    }
}
