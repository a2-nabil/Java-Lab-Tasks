import java.util.Arrays;

public class Task06 {
    public static void main(String[] args) {
        int[] nxtArr = { 0, 1, 0, 3, 12 };
        System.out.println("Sample Input: " + Arrays.toString(nxtArr));
        int nxtIndex = 0;
        for (int i = 0; i < nxtArr.length; i++) {
            if (nxtArr[i] != 0) {
                nxtArr[nxtIndex] = nxtArr[i];
                nxtIndex++;
            }
        }
        while (nxtIndex < nxtArr.length) {
            nxtArr[nxtIndex] = 0;
            nxtIndex++;
        }
        System.out.println("Output: " + Arrays.toString(nxtArr));
    }
}
