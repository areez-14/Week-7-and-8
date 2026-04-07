import java.util.Scanner;

public class Problem2 {
     public static int findSum(int n) {
        int sum = 0;
        for(int i = 1;i <= n;i++) {
            sum = sum + i;
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = in.nextInt();

        int result = findSum(n);
        System.out.println("The sum of first " + n + " natural numbers is " + result);

        in.close();
    }
}
