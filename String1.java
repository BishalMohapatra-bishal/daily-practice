public class String1 {
    public static void main(String[] args) {
        String line = "image.png";

        int last = line.lastIndexOf(".");
        System.out.println(last);

        String subStr = line.substring(last);

        System.out.println(subStr);
    }
}
