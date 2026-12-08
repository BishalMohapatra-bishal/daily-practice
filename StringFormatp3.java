public class StringFormatp3 {
    public static void main(String[] args) {
        int hour = 9;
        int minutes = 5;
        int second = 42;

        System.out.println(String.format("%02d:%02d:%02d", hour, minutes, second));
    }
}

// 09:05:42
