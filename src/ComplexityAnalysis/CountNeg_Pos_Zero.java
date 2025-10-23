package ComplexityAnalysis;

public class CountNeg_Pos_Zero { //Count Negatives, Positives, and Zeros
    static void Task1(){
        int[] arr = {-1, 5, 8, 0, -2, 9, 11, -6, 14, 19, 20};
        int negative = 0, positive = 0, zero = 0;

        for(int i = 0; i<arr.length; i++){
            if(arr[i] < 0){
                negative++;
            }
            if(arr[i] > 0 ){
                positive++;
            }
            if(arr[i] == 0){
                zero++;
            }
        }
        System.out.println("Positive: "+ positive);
        System.out.println("Negative: "+ negative);
        System.out.println("Zero: "+ zero);
    }
    public static void main(String[] args){
        Task1();
    }
}
