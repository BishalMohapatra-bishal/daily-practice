public class SumOfOneToN {
    public static void main(String[] args) {
        sumToN(10);
    }

    public static void sumToN(int n) {
        if (n <= 0) {
            System.out.println("The value cant be zero or less than that");
            return ;
        } 

        int sum = 0;
        for(int i = 1; i <= n; i++) {
            sum += i;
        }
            System.out.println(sum);
    }
}
