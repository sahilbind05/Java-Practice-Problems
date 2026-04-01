import java.util.Scanner;

class ArraySumAvg {
public static void main(String[] args) {
    System.out.println("Welcome to Array Sum and Avarage");
    int[] numArray = ArrayUtility.inputArray();
    long sum= sum(numArray);
    double avg=avarage(numArray);
    System.out.println("Sum of the numers is: "+sum);
    System.out.println("Avarage of the numbers is: "+avg);
}
    public static long sum (int []numArray){
        long sum =0;
        int i = 0 ;
        while (i<numArray.length) {
            sum+= numArray[i];
            i++;
        }
        return sum;
    }
    public static double avarage(int []numArray){
        long sum =sum(numArray);
        return (sum/numArray.length);
    }
}