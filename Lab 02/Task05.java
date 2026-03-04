import java.util.Arrays;

public class Task05 {
    public static void main(String[] args) {
        int[] nxtArr = { 2, 7, 11, 15 };
        int nxtTarget = 9;
        System.out.println("Sample Input: " + Arrays.toString(nxtArr) + ", Target = " + nxtTarget);
        int nxtFirst = 0;
        int nxtSecond = 0;
        for (int i = 0; i < nxtArr.length - 1; i++) {
            for (int j = i + 1; j < nxtArr.length; j++) {
                if (nxtArr[i] + nxtArr[j] == nxtTarget) {
                    nxtFirst = nxtArr[i];
                    nxtSecond = nxtArr[j];
                }
            }
        }
        System.out.println("Output: [" + nxtFirst + ", " + nxtSecond + "]");
    }
}
