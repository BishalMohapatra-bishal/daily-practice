public class IsEvenOrOdd {
    public static void main(String[] args) {
        System.out.println(isEven(8));
        System.out.println(isEven(0));
        System.out.println(isEven(-1));
    }

    public static boolean isEven(int num) { 
        return num % 2 == 0;
    }
}
