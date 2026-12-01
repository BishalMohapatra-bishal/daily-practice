package InterviewJavaQuestions;

import java.util.Arrays;

public class AnagramsCheckIQ {
    public static void main(String[] args) {
       System.out.println( AnagramCheck.areAnagrams("silent", "listen"));
    }
}

class AnagramCheck {
    public static boolean areAnagrams(String s1, String s2) {
        if (s1 == null || s2 == null || s1.length() != s2.length()) return false;
        char[] a = s1.toLowerCase().toCharArray();
        char[] b = s2.toLowerCase().toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        return Arrays.equals(a, b);
    }
}
