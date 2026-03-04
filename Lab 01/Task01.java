public class Task01 {
    public static void main(String[] args) {
        System.out.println("1 to 10 using FOR loop:");
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + " ");
        }
        
        System.out.println();
        System.out.println("10 to 1 using WHILE loop:");
        int j = 10;
        while (j >= 1) {
            System.out.print(j + " ");
            j--;
        }
    }
}
