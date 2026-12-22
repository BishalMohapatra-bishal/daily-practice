public class ReverseAWord {
    public static void main(String[] args) {
        System.out.println(reverse("hello"));
    }
    public static String reverse(String word) {
        if(word == null) return null;

        String reverseWord = "";

        for(int i = word.length() - 1; i >= 0; i--) {
           reverseWord += word.charAt(i);
        }
        return reverseWord;
    }
}

