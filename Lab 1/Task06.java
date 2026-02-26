public class Task06 {
    public static void main(String[] args) {
        int first = 0;
        int second = 1;
        int next = 0;
        
        for (int i = 3; i <= 25; i++) {
            next = first + second;
            first = second;
            second = next;
        }
        
        System.out.println("The 25th Fibonacci number is: " + second);
    }
}
