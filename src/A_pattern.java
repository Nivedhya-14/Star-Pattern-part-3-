import java.util.Scanner;
public class A_pattern {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter the value of n:");
        int n = s.nextInt();
        pattern(n);
    }

    static void pattern(int n) {
        for(int i=0;i<n;i++){
            for(int j=0;j<=n/2;j++) {
                if ((j == 0 || j == n / 2) && i != 0 || i ==0 || j != n / 2 && i == n / 2) {
                    System.out.print(" *");
                } else {
                    System.out.print("  ");
                }
            }
                System.out.println();
                }
            }
        }

