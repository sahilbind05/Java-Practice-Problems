import java.util.Scanner;

class delElm {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Arr deletion");
        int [] numArr = ArrayUtility.inputArray();
        System.out.print("Enter the num you want to del: ");
        int numdelet = input.nextInt();
        int[] newArr = deletenum(numArr, numdelet);
        ArrayUtility.displayArr(newArr);

    }
    public static int[]deletenum(int [] numArr,int numdelet){
        int occ = NumOfOccurrences.noOfOccurrences(numArr, numdelet);
        if (occ==0){
            return numArr;
        }
        int newSize = numArr.length-occ;
        int[]newArr=new int[newSize];

        int i =0,j=0;
        while (i<numArr.length) {
            if (numArr[i]!=numdelet){
                newArr[j]=numArr[i];
                j++;
            }
            i++;
        }
        return newArr;
    }
}
