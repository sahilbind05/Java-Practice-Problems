class isShoertedArr {
    public static void main(String[] args) {
        System.out.println("Welcome to Array shorting check post\n");
        int[] numArr= ArrayUtility.inputArray();
        boolean isInc = isIncrese(numArr);
        boolean isDec = isDecrese(numArr);
        if (isDec||isInc){
            System.out.println("Your Arr is Shorted");
        }else{
            System.out.println("Your Arr is not Shorted");
        }
    }
    public static boolean isIncrese (int[] numArr){
        int i = 1;
        while (i<numArr.length) {
            if(numArr[i]<numArr[i-1]){
                return false;
            }
            i++;
        }
        return true;
    }

    public static boolean isDecrese (int[] numArr){
        int i = 1 ;
        while (i<numArr.length) {
            if (numArr[i]>numArr[i-1]){
                return false;
            }
            i++;
        }
        return true;
    }
}
