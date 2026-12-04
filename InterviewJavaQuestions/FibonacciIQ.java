package InterviewJavaQuestions;

public class FibonacciIQ {
    public static void main(String[] args) {
        System.out.println(Fibonacci.printFibonacci(0););
    }
}

class Fibonacci {
    public static void printFibonacci(int count) {
        int a = 0, b = 1;
        for (int i = 0; i < count; i++) {
            System.out.print(a + (i < count - 1 ? " " : ""));
            int next = a + b;
            a = b;
            b = next;
        }
    }
}
