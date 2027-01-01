package InterviewJavaQuestions;

import java.util.HashSet;
import java.util.Set;

public class FindDuplicateIQ {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 5 ,6 , 6, 7, 8, 9, 10, 10};

        System.out.println(FindDuplicates.duplicates(arr));
    }
}

class FindDuplicates {
    public static Set<Integer> duplicates(int[] arr) {
        Set<Integer> seen = new HashSet<>();
        Set<Integer> dupes = new HashSet<>();
        for (int num : arr) {
            if (!seen.add(num)) {
                dupes.add(num);
            }
        }
        return dupes;
    }
}