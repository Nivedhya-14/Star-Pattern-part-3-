import java.util.Scanner;

public class Diamond{
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter the value of n:");
        int n = s.nextInt();
        pattern(n);
    }

    static void pattern(int n) {
        for (int i = 1; i <= 2 * n; i++) {
            int col = i > n ? 2 * n - i : i;
            int space=  i > n ?  i :2 *n- i;
            for (int j = 0; j <=space; j++) {
                System.out.print(" ");}
            for (int k = 1; k <= col; k++) {
                System.out.print("* ");
            }
            System.out.println();}}}



