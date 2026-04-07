import java.util.Scanner;

public class Problem5 {
    public boolean canStudentVote(int age) {
        if(age < 0){
            return false;
        }
        if(age >= 18){
            return true;
        } 
        else {
            return false;
        }
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int[] ages = new int[10];
        Problem5 obj = new Problem5();

        for (int i = 0;i < 10;i++) {
            System.out.print("Enter age of student " + (i + 1) + ": ");
            ages[i] = in.nextInt();

            boolean canVote = obj.canStudentVote(ages[i]);

            if(ages[i] < 0){
                System.out.println("Invalid age. Cannot vote.");
            } 
            else if(canVote){
                System.out.println("Student can vote.");
            } 
            else{
                System.out.println("Student cannot vote.");
            }
        }
        in.close();
    }
}
