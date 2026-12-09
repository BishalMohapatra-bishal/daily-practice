public class String1 {
    public static void main(String[] args) {
        String line = "image.png";

        int last = line.lastIndexOf(".");
        System.out.println(last);

        String subStr = line.substring(last);

        System.out.println(subStr);

        String fileName = "file.pdf";

        int last2 = fileName.lastIndexOf(".");

        System.out.println(last2);

        String sub2 = fileName.substring(last2);

        System.out.println(sub2);

        
    }
}
