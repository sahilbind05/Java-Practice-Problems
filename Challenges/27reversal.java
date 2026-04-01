import java.util.Scanner;

class reversal{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(" Lets reverse the digits \n");
        System.out.print("Please enter the num : ");
        int num = input.nextInt();
        int reversal= reversed(num);
        System.out.println("The reversed num is: "+reversal);
    }
    public static int reversed (int num ){
        int newnum = 0;
        while (num>0) {
            newnum = newnum * 10 + num%10;
            num = num /10;
            
        } 
        return newnum;
    }
}
    
