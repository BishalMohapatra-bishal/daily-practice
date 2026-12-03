package InterviewJavaQuestions;

public class PrimeCheckIQ {
    public static void main(String[] args) {
        System.out.println();

        if (PrimeCheck.isPrime(2)) {
            System.out.println("Is a prime number");
        } else {
            System.out.println("Not a prime number");
        }
    }
}
class PrimeCheck {
    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;

        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }
}