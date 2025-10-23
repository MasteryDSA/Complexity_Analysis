package ComplexityAnalysis;

public class FindSumAndAverage {

    static void Task1(){
        int[] arr = {-1, 5, 8, 0, -2, 9, 11, -6, 14, 19, 20};
        int sum = 0;
        double average = 0;

        for(int i=0; i < arr.length; i++){
            sum += arr[i];
            average = sum/arr.length;
        }
        System.out.println("Sum: "+ sum);
        System.out.println("Average: "+ average);
    }

    public static void main (String[] args){
        Task1();
    }
}
