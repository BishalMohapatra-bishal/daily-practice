package InterviewJavaQuestions;

import java.util.Set;
import java.util.HashSet;

public class PairSumIQ {
    public static void main(String[] args) {
        int[] arrsum = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        PairSum.printPairs(arrsum, 11);
    }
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