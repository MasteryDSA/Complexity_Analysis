package ComplexityAnalysis;

public class FindSecLargest_SecSmallest { //Find the Second Largest and Smallest Number

    static void Task1() {
        int[] arr = {-1, 5, 8, 0, -2, 9, 11, -6, 14, 19, 20};

        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            int num = arr[i];

            if (num < smallest) {
                secondSmallest = smallest;
                smallest = num;
            }if (num < secondSmallest && num != smallest) {
                secondSmallest = num;
            }

            if (num > largest) {
                secondLargest = largest;
                largest = num;
            }if (num > secondLargest && num != largest) {
                secondLargest = num;
            }
        }

        System.out.println("Second Smallest: " + secondSmallest);
        System.out.println("Second Largest: " + secondLargest);
    }

    public static void main(String[] args) {
        Task1();
    }
}
