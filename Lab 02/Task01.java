import java.util.Arrays;

public class Task01 {
    public static void main(String[] args) {
        int[] nxtNumbers = { 5, 3, 9, 2, 1, 7 };
        System.out.println("Sample Input: " + Arrays.toString(nxtNumbers));
        int nxtMin = nxtNumbers[0];
        int nxtMax = nxtNumbers[0];
        for (int i = 1; i < nxtNumbers.length; i++) {
            if (nxtNumbers[i] < nxtMin) {
                nxtMin = nxtNumbers[i];
            }
            if (nxtNumbers[i] > nxtMax) {
                nxtMax = nxtNumbers[i];
            }
        }
        System.out.println("Output: Minimum = " + nxtMin + ", Maximum = " + nxtMax);
    }
}
