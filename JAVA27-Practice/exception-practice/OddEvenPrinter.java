public class OddEvenPrinter {
    private int current = 1;
    private final int max;

    public OddEvenPrinter(int max) {
        this.max = max;
    }

    public void printOdd() {
        
        if (max % 2 != 0) {
            System.out.println(max);
        }
    }

    public void printEven() {
        if (max % 2 == 0) {
            System.out.println(max);
        }
    }

    public static void main(String[] args) {
        OddEvenPrinter printer = new OddEvenPrinter(10);
        
    }
}