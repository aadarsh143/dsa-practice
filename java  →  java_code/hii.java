// public class Recursion {
//     public static void main(String[] args) {
//         String str1 = "abc";
//         int count = 0;

//         for (int i = 0; i < str1.length(); i++) {
//             for (int j = i; j < str1.length(); j++) {
//                 if (str1.charAt(i) == str1.charAt(j)) {
//                     count++;
//                 }
//             }
//         }

//         System.out.println("Count: " + count);
//     }
// }

// public class Main {
//     public static void main(String[] args) {
//         String str1 = "abc";
//         char remove = 'a';
//         String result = "";

//         for (int i = 0; i < str1.length(); i++) {
//             if (str1.charAt(i) != remove) {
//                 result += str1.charAt(i);
//             }
//         }

//         System.out.println(result);
//     }
// }

public class hii {
    public static void main(String[] args) {
        String str1 = "12";
        String str2 = "3";
        int num1 = 0;
        int num2 = 0;

        // Convert str1 to integer
        for (int i = 0; i < str1.length(); i++) {
            num1 = num1 * 10 + (str1.charAt(i) - '0');
        }

        // Convert str2 to integer
        for (int i = 0; i < str2.length(); i++) {
            num2 = num2 * 10 + (str2.charAt(i) - '0');
        }

        int sum = num1 + num2;

        System.out.println("Sum: " + sum);
    }
}