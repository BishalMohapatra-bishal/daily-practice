package InterviewJavaQuestions;

import java.util.LinkedHashMap;
import java.util.Map;

public class NonRepeatingCharIQ {
    public static void main(String[] args) {
        System.out.println(FirstNonRepeating.firstUniqueChar("hggkkffllmmdde"));
    }
    
}

class FirstNonRepeating {
    public static Character firstUniqueChar(String str) {
        if (str == null || str.isEmpty()) return null;
        Map<Character, Integer> freq = new LinkedHashMap<>();
        for (char c : str.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }
        return null;
    }
}
  