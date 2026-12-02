package InterviewJavaQuestions;

import java.util.Set;
import java.util.HashSet;

public class PairSumIQ {
    
}

class PairSum {
    public static void printPairs(int[] arr, int target) {
        Set<Integer> seen = new HashSet<>();
        for (int num : arr) {
            int complement = target - num;
            if (seen.contains(complement)) {
                System.out.println("(" + complement + ", " + num + ")");
            }
            seen.add(num);
        }
    }
}