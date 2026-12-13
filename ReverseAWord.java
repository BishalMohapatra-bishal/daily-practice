public class ReverseAWord {
    public static void main(String[] args) {
        System.out.println(reverse("hello"));
    }
    public static String reverse(String word) {
        if(word == null) return null;

        String reverseWord = null;

        for(int i = word.length() - 1; i >= 0; i--) {
            byte[] byteWord = word.getBytes();
            reverseWord += byteWord[i];
        }
        return reverseWord;
    }
}
