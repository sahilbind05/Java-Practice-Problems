import java.util.Scanner;

class SimpleIntresest {
public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.println("Welcome to Intrest calculator ");
    System.out.print("Please enter the Princpal amount in Rs: ");
    int p = input.nextInt();
    System.out.print("Now enter the time duration in year: ");
    float y = input.nextFloat();
    System.out.print("now inter the rate of intrest rate in %: ");
    float r = input.nextFloat();

    float si = (p*y*r)/100;
    System.out.println("The Simple intrest is:"+si +" Rupees");

}
    
}