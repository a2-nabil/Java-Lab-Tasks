import java.util.Arrays;

public class Task04 {
    public static void main(String[] args) {
        int[] nxtArr = { 1, 2, 4, 5, 6 };
        System.out.println("Sample Input: " + Arrays.toString(nxtArr));
        int nxtN = nxtArr.length + 1;
        int nxtExpectedSum = nxtN * (nxtN + 1) / 2;
        int nxtActualSum = 0;
        for (int i = 0; i < nxtArr.length; i++) {
            nxtActualSum = nxtActualSum + nxtArr[i];
        }
        int nxtMissing = nxtExpectedSum - nxtActualSum;
        System.out.println("Output: " + nxtMissing);
    }
}
