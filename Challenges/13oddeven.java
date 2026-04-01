import java.util.Scanner;

public class oddeven {
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.println("Welcome to eben odd calculator");
    System.out.print("Please enter thr number: ");
    int num = input.nextInt();
    
    if(num%2==0){
        System.out.println("Number is even");
    }else{
        System.out.println("Number id odd");
    }

}
}
