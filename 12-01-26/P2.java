public class P2 {
    public static void main(String args[]) {
        int a = 5;
        int b = 10;

        System.out.println("Before swapping The value of a = " + a + " b = " + b);

        a = b + a; // 5 + 10 = 15
        b = a - b; // 15 - 10 = 5
        a = a - b; // 15 - 5 = 10

        System.out.println("After swapping The value of a = " + a + " b = " + b);

//        System.out.println(a);
//        System.out.println(b);

    }
}
