package InterviewJavaQuestions;

import java.util.Scanner;

public class PalindromeIQ {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your word");

        String word = sc.nextLine();
        if (CheckPalindrome.isAPalindrome(word)) {
            System.out.println(word + " : is a palindrome");
        } else {
            System.out.println(word + " : is not a palindrome");
        }
        
    }
}

class CheckPalindrome {
    public static boolean isAPalindrome(String word) {
       if (word == null) return false;
        int left = 0, right = word.length() - 1;
        while (left < right) {
            if (word.charAt(left) != word.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;


    }
}