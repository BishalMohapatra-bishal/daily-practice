import java.util.Scanner;

public class P3 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your value:- ");
        String value = sc.nextLine();
        String check = "";

        for(int i = value.length()-1; i >=0; i--) {
            check += value.charAt(i);
        }
        if (value.equals(check)) {
            System.out.println("This is a Palindrome");
        } else {
            System.out.println("This is not a Palindrome");
        }
        sc.close();

    }
}
