import java.util.*;
public class Half_diamond {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter the value of n:");
        int n = s.nextInt();
        pattern(n);
    }

    static void pattern(int n) {
        for (int i = 1; i <= 2 * n; i++) {
            int col = i > n ? 2 * n - i : i;
                for (int k = 1; k <= col; k++) {
                    System.out.print("* ");
                }
                System.out.println();

            }
        }
    }

