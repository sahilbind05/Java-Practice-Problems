class digonalsum2dArr {
    public static void main(String[] args) {
        System.out.println("Welcome to Diagonal Sum of 2D Array");
        int [][] numArr = ArrayUtility.input2DArray();
        long sum = sumOfDaigonals(numArr);
        System.out.println("Sum of Daigonal elememnt is:"+sum);

    }
    public static long sumOfDaigonals(int[][]numArr){
        long leftSum =sumOfLeftDaigonals(numArr);
        long rightSum=sumOfRightDaigonals(numArr);
        long sum = leftSum+rightSum;
        if (numArr.length%2 !=0){
            int ind = numArr.length/2;
            sum -= numArr[ind][ind];
        }
        return sum;
    }

     public static long sumOfLeftDaigonals(int[][]numArr){
        long sum = 0;
        int i = 0;
        while (i<numArr.length) {
            sum +=numArr[i][i];
            i++;
        }
        return sum;
    }
     public static long sumOfRightDaigonals(int[][]numArr){
        long sum = 0;
        int i = 0;
        while (i<numArr.length) {
            int j = numArr.length-i-1;
            sum +=numArr[i][j];
            i++;
        }
        return sum;
    }
}
