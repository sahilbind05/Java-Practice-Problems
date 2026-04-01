import java.util.Scanner;

class lcm {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Lets check lcm \n");
        System.out.print("Please enter your first num : ");
        int first = input.nextInt();
        System.out.print("Now , Enter your second num :");
        int second = input.nextInt();
        int lcm = finalLcm(first, second);
        System.out.println("LCM of these num Is :"+lcm);

    }
    public static int finalLcm(int first,int second){
        int i = 1;
        while (true) {
            int factor = first* i ;
            if (factor %second==0) {
                return factor;
            } 
            i++;
                    
                }
            }
            
        
        }

