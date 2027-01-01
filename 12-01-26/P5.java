import java.util.Scanner;

public class P5 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int hold = 0;

        System.out.println("Enter the number you want to start with:- ");
        int start = sc.nextInt();

        System.out.println("Enter the length you want to go upto:- ");
        int length = sc.nextInt();

        for (int i = start; i <= length; i++) {
//            System.out.println(i + "hii");
            System.out.println(hold + i);
            hold = i;//0
            System.out.println(hold + i + "//////");
        }

    }
}
