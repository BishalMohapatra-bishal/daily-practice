package InterviewJavaQuestions;

import java.util.Scanner;

public class ReverseIQ { 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Please give your input");
        String str = sc.nextLine();
        System.out.println(ReverseString.reverse(str));
        sc.close();
    }
}


class ReverseString {
    public static String reverse(String str) {
        if (str == null) return null;
        char[] chars = str.toCharArray();
        int left = 0, right = chars.length - 1;
// HELLO --> OLLEH
// BISHAL --> LAHSIB 
// 0 < 5 B - L
// 1 < 4 I - A
// 2 < 3 S - H
// 3 < 2 FALSE
        while (left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            left++;
            right--;
        }
        return new String(chars);
    }
}

