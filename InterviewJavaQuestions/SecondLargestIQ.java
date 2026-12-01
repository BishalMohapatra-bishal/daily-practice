package InterviewJavaQuestions;

public class SecondLargestIQ {
    public static void main(String[] args) {

        int[] arrsl = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.println(SecondLargest.findSecondLargest(arrsl));
    }
}

class SecondLargest {
    public static int findSecondLargest(int[] arr) {
        if (arr == null || arr.length < 2) {
            throw new IllegalArgumentException("Array must have at least two elements");
        }
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > largest) {
                secondLargest = largest;
                largest = num;
            } else if (num > secondLargest && num != largest) {
                secondLargest = num;
            }
        }
        return secondLargest;
    }
}
