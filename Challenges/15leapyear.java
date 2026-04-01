import java.util.Scanner;

class leapyear {
public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.println("Welcome to new year calculator");
    System.out.print("Please enter the year you want to check: ");
    int year = input.nextInt();

    if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0 )){
        System.out.println("Its a leap year");
    }else{
        System.out.println("Its not a leap year");
    }
}    
}
