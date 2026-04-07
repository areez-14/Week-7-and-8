import java.util.Scanner;

public class Problem1{
    public static double calculateSI(double principal, double rate, double time) {
        return (principal * rate * time) / 100;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter Principal: ");
        double principal = in.nextDouble();

        System.out.print("Enter Rate of Interest: ");
        double rate = in.nextDouble();

        System.out.print("Enter Time: ");
        double time = in.nextDouble();

        double si = calculateSI(principal, rate, time);

        System.out.println("The Simple Interest is " + si + " for Principal " + principal + ", Rate of Interest " + rate + " and Time " + time);

        in.close();
    }
}
