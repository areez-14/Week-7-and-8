import java.util.Scanner;

public class Problem4 {
    public static int recursiveSum(int n) {
        if(n == 1){
            return 1;
        }
        return n + recursiveSum(n - 1);
    }
    public static int formulaSum(int n) {
        return n * (n + 1) / 2;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int n = in.nextInt();

        if(n <= 0){
            System.out.println("Enter a natural number");
            return;
        }
        int sumRecursive = recursiveSum(n);
        int sumFormula = formulaSum(n);

        System.out.println("Sum using recursion: " + sumRecursive);
        System.out.println("Sum using formula: " + sumFormula);

        if(sumRecursive == sumFormula){
            System.out.println("Both results are correct and equal.");
        } 
        else{
            System.out.println("Results are not equal. There is an error.");
        }
        in.close();
    }
}
