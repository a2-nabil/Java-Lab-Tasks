import java.util.Arrays;

public class Task02 {
    public static void main(String[] args) {
        int[] nxtArr = { 1, 2, 3, 4, 5 };
        System.out.println("Sample Input: " + Arrays.toString(nxtArr));
        int[] nxtReversed = new int[nxtArr.length];
        for (int i = 0; i < nxtArr.length; i++) {
            nxtReversed[i] = nxtArr[nxtArr.length - 1 - i];
        }
        System.out.println("Output: " + Arrays.toString(nxtReversed));
    }
}
