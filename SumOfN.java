// import java.util.Scanner;

// public class SumOfN {
//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         System.out.print("Kitne numbers add karne hain? ");
//         int n = sc.nextInt();

//         int sum = 0;

//         for (int i = 1; i <= n; i++) {
//             System.out.print("Number " + i + ": ");
//             int num = sc.nextInt();

//             sum = sum + num;
//         }

//         System.out.println("Total Sum = " + sum);
//     }
// }
import java.util.Scanner;

public class SumOfN {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Kitne numbers add karne hain? ");
        int n = sc.nextInt();

        long sum = 0;

        for (int i = 1; i <= n; i++) {

            System.out.print("Number " + i + ": ");

            long num = sc.nextLong();

            sum += num;
        }

        System.out.println("Total Sum = " + sum);
    }
}