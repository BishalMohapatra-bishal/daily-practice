public class StringFormatp2 {
    public static void main(String[] args) {
        String user = "bishal_dev";
        int level = 5;
        boolean active = true;

        String output = String.format("User: %s | Level: %d | Active: %b", user, level, active);
        System.out.println(output);

    }
}

// User: bishal_dev | Level: 5 | Active: true