import java.util.Arrays;

public class Task03 {
    public static void main(String[] args) {
        int[] nxtArr = { 1, 1, 2, 2, 3, 4, 5, 5 };
        System.out.println("Sample Input: " + Arrays.toString(nxtArr));
        int nxtCount = 1;
        for (int i = 1; i < nxtArr.length; i++) {
            if (nxtArr[i] != nxtArr[i - 1]) {
                nxtCount++;
            }
        }
        int[] nxtResult = new int[nxtCount];
        nxtResult[0] = nxtArr[0];
        int nxtIndex = 1;
        for (int i = 1; i < nxtArr.length; i++) {
            if (nxtArr[i] != nxtArr[i - 1]) {
                nxtResult[nxtIndex] = nxtArr[i];
                nxtIndex++;
            }
        }
        System.out.println("Output: " + Arrays.toString(nxtResult));
    }
}
